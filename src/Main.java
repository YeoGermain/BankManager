public class Main
{
    public static void main(String[] args)
    {
        // Création des comptes avec numéro, solde et limite
        CheckingAccount compteCourant = new CheckingAccount("6847407791", 200000.0, 2000000.0);

        SavingsAccount compteEpargne = new SavingsAccount("3756546443", 650000.0, 5000000.0);

        COD CertificatDepot = new COD("4561237890", 200000.0, 2000000.0);


        // Affichage des informations initiales des comptes
        System.out.println("Compte courant: " + "Numéro du compte: " + compteCourant.account + ", " +
                "Solde du compte: " + compteCourant.balance + ", " +
                "Limite: " + compteCourant.limit);

        System.out.println("Compte épargne: " + "Numéro du compte: " + compteEpargne.account + ", " +
                "Solde du compte: " + compteEpargne.balance + ", " +
                "Limite: " + compteEpargne.limit);

        System.out.println("Certificat de dépôt: " + "Numéro du compte: " + CertificatDepot.account + ", " +
                "Solde du compte: " + CertificatDepot.balance + ", " +
                "Limite: " + CertificatDepot.limit);


        System.out.println("\n");

        // Modification des informations des comptes
        compteCourant.account = "877454539";
        compteCourant.balance = 305000;
        compteCourant.limit = 1000000;

        compteEpargne.account = "733236323";
        compteEpargne.balance = 35000;
        compteEpargne.limit = 200000;

        CertificatDepot.account = "2544653166";
        CertificatDepot.balance = 1300000;
        CertificatDepot.limit = 4000000;

        System.out.println("Après les modifications: ");

        System.out.println("\n");
        // Affichage des informations après modification
        System.out.println("Compte courant: " + "Numéro du compte: " + compteCourant.account + ", " +
                "Solde du compte: " + compteCourant.balance + ", " +
                "Limite: " + compteCourant.limit);

        System.out.println("Compte épargne: " + "Numéro du compte: " + compteEpargne.account + ", " +
                "Solde du compte: " + compteEpargne.balance + ", " +
                "Limite: " + compteEpargne.limit);

        System.out.println("Certificat de dépôt: " + "Numéro du compte: " + CertificatDepot.account + ", " +
                "Solde du compte: " + CertificatDepot.balance + ", " +
                "Limite: " + CertificatDepot.limit);
    }
}