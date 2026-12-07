package DetectiveInvestigationSystem;

public class EvidenceFactory {

    public static Evidence createEvidence(
            String type,
            int id,
            String description) {

        if (type.equalsIgnoreCase("fingerprint")) {
            return new FingerPrint(id, description);
        }

        if (type.equalsIgnoreCase("photograph")) {
            return new Photograph(id, description);
        }

        if (type.equalsIgnoreCase("cctv")) {
            return new CCTVFootage(id, description);
        }

        throw new IllegalArgumentException("Unknown evidence type");
    }
}