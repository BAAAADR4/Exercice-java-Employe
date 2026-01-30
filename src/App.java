public class App {
        public static void main(String[] args) {
                Employe e1 = new Employe("badr", 22, "alessandro", 2000);
                Employe e2 = new Employe("leo", 35, "messi", 2500);
                String prenom2 = "pedro";
                AffichierDetaillsEmploye(e1);
                AffichierDetaillsEmploye(e2);
                int pourcentageAugmentation = 20;
                e2.augmenterSalaire(pourcentageAugmentation);
                e1.setPrenom(prenom2);
                AffichierDetaillsEmploye(e2);
                AffichierDetaillsEmploye(e1);
        }

        static void AffichierDetaillsEmploye(Employe x) {
                System.out.println("nom: " + x.getNom() + " age : " + x.getAge() + " prénom : " + x.getPrenom()
                                + " salaire :" + x.getSalaire());
        }

}
