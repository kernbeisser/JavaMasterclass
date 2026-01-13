public class FlourPacker {
    // write code here
    public static boolean canPack(int bigCount, int smallCount, int goal) {
    
    // Negative parameters
    if (bigCount < 0 || smallCount < 0 || goal < 0) {
        return false;
    }

    int bigBagKilos = bigCount * 5;

    int bigBagsToUse = Math.min(goal / 5, bigCount);

    int kilosFromBigBags = bigBagsToUse * 5;

    int remaining = goal - kilosFromBigBags;

    return smallCount >= remaining;
}

}