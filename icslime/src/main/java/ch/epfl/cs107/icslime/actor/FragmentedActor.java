package ch.epfl.cs107.icslime.actor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

// Represents a character able to pick up fragments.
public abstract class FragmentedActor extends ICSlimeActor {

    private static int STARTING_RED_FRAGMENTS = 25;

    private int currentWidth = 1;
    private int currentHeight = 1;

    // inventory containing how many fragments we have of each.
    private Map<FragmentType, Integer> fragmentInventory = new HashMap<FragmentType, Integer>();

    @Override
    public void update(float deltaTime) {
         //attempt growth, if still
        if (!this.isDisplacementOccurs()) {

            // remove and re-add our cells to the area.
            // the area contains our cells independently of how getCurrentCells()
            // is defined, so for our cells to actually adequately be updated,
            // we need to update our cells in the area.
            getOwnerArea().leaveAreaCells(this, getCurrentCells());
            boolean growthSuccess = this.attemptGrowth();
            getOwnerArea().enterAreaCells(this, getCurrentCells());
            if (growthSuccess) {
                this.successfulGrowthAftermath();
            }
        }
        super.update(deltaTime);
    }

    // every frame, check if growth is necessary to reach desired width & height,
    // and update size accordingly if possible
    // the return boolean is whether the operation was successful.
    private boolean attemptGrowth() {

        int desiredWidth = this.getFragmentCount(FragmentType.GREEN);
        int desiredHeight = this.getFragmentCount(FragmentType.BLUE);
        // skip code if we're already at the desired size.
        if (desiredHeight == this.currentHeight && desiredWidth == this.currentWidth) return false;
        // SHRINK if less fragments than current size.
        if (desiredHeight < currentHeight) {
            this.currentHeight = desiredHeight;
            return true; // end here.
        }
        if (desiredWidth < currentWidth) {
            this.currentWidth = desiredWidth;
            return true; // end here.
        }

        // if more than current size, grow.
        // grow in most-behind direction first, then the next
        int widthDelta = desiredWidth - currentWidth;
        int heightDelta = desiredHeight - currentHeight;
        if (widthDelta < heightDelta) {
            // try to increase height
            boolean success = attemptHeightGrowth();
            if (success) return true;
            // if failed, and a width growth is required, try that instead.
            if (widthDelta > 0) {
                boolean secondSuccess = attemptWidthGrowth();
                return secondSuccess;
            }
            else return false;
        }
        else {
            boolean success = attemptWidthGrowth();
            if (success) return true;
            if (heightDelta > 0) {
                boolean secondSuccess = attemptHeightGrowth();
                return secondSuccess;

            }
            else return false;
        }
    }
    // Attempts to grow height by one. Returns whether this was successful.
    private boolean attemptHeightGrowth() {
        if (areAdjascentCellsTraversibleInDirection(Orientation.UP)) {
            this.currentHeight += 1;
            return true; // TEMPORARY
        }
        else return false;
    }
    // Attempts to grow width by one. Returns whether this was successful.
    private boolean attemptWidthGrowth() {
        if (areAdjascentCellsTraversibleInDirection(Orientation.RIGHT)) {
            this.currentWidth += 1;
            return true; // TEMPORARY
        }
        else return false;
    }
    // checks if the adjascent cells are traversible (returns true for iswhatever) in a given
    // direction
    private boolean areAdjascentCellsTraversibleInDirection(Orientation orientation) {
        List<DiscreteCoordinates> currentCells = this.getCurrentCells();
        // iterate over all of our cells
        for (DiscreteCoordinates cell : currentCells) {
            // check the adjascent cell in the desired direction
            DiscreteCoordinates cellToCheck = cell.jump(orientation.toVector());
            // if it is not one of our own cells,
            if (!this.getCurrentCells().contains(cellToCheck)) {
                // perform the check.
                boolean canEnter = getOwnerArea().canEnterAreaCells(this, Collections.singletonList(cellToCheck));
                // if it can't be entered, simply return false immediately, no need
                // to check the others.
                if (!canEnter) return false;
            }
        }
        // if no cell was flagged as unentrable, return true.
        return true;
    }

    // As defined in GhostPlayer.java of tutorial 2.
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        List<DiscreteCoordinates> currentCells = new ArrayList<DiscreteCoordinates>();
        for (int x = 0; x < currentWidth; x++) {
            for (int y = 0; y < currentHeight; y++) {
                currentCells.add(getCurrentMainCellCoordinates().jump(new Vector(x, y)));
            }
        }
        return currentCells;
    }

    public FragmentedActor(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        super(area, orientation, coordinates);
        this.fragmentInventory.put(FragmentType.RED, STARTING_RED_FRAGMENTS);
        this.fragmentInventory.put(FragmentType.BLUE, 1);
        this.fragmentInventory.put(FragmentType.GREEN, 1);
    }

    public int getFragmentCount(FragmentType fragmentType) {
        return this.fragmentInventory.get(fragmentType);
    }
    private void setFragmentCount(FragmentType fragmentType, int count) {
        this.fragmentInventory.replace(fragmentType, count);
    }
    public void addFragments(FragmentType fragmentType, int count) {
        this.fragmentInventory.merge(fragmentType, count, Integer::sum);
    }
    public void removeFragments(FragmentType fragmentType, int count) {
        // cannot go below 1
        if (count >= this.getFragmentCount(fragmentType)) {
            this.setFragmentCount(fragmentType, 1);
            return;
        }
        this.fragmentInventory.merge(fragmentType, -count, Integer::sum);
    }
    public int getCurrentWidth() {
        return this.currentWidth;
    }
    public int getCurrentHeight() {
        return this.currentHeight;
    }

    // runs when growth occurs.
    protected abstract void successfulGrowthAftermath();

    // Attemps to throw a fragment if possible.
    protected void throwFragment(FragmentType fragmentType) {
        System.out.println("Trying to shoot a fragment: " + fragmentType);
        // return if we don't have "ammo".
        if (getFragmentCount(fragmentType) <= 1) {
            return;
        }
        // find the first clear cell in our FOV.
        for (DiscreteCoordinates cellInFOV : this.getFieldOfViewCells()) {
            if (getOwnerArea().canEnterAreaCells(new FragmentBullet(getOwnerArea(), getOrientation(), getCurrentMainCellCoordinates(), fragmentType), Collections.singletonList(cellInFOV))) {
                System.out.println("Actually shooting a fragment: " + fragmentType);
                this.removeFragments(fragmentType, 1);
                getOwnerArea().registerActor(new FragmentBullet(getOwnerArea(), getOrientation(), cellInFOV, fragmentType));
                return;
            }
        }
    }
}
