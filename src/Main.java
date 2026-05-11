public class Main {

    public static void main(String[] args){

        // Création du gestionnaire de contacts
        ContactsManager myContactsManager = new ContactsManager();

        // Création du premier contact
        Contact contact1 = new Contact();

        // Nom du contact
        contact1.name = "Samuel";

        // Numéro du contact
        contact1.phoneNumber = "0104387574";

        // Ajout du contact
        myContactsManager.addContact(contact1);

        // Création du deuxième contact
        Contact contact2 = new Contact();

        // Nom du contact
        contact2.name = "Joseph";

        // Numéro du contact
        contact2.phoneNumber = "0141254293";

        // Ajout du contact
        myContactsManager.addContact(contact2);

        // Création du troisième contact
        Contact contact3 = new Contact();

        // Nom du contact
        contact3.name = "Moriarty";

        // Numéro du contact
        contact3.phoneNumber = "0152388860";

        // Ajout du contact
        myContactsManager.addContact(contact3);

        // Création du quatrième contact
        Contact contact4 = new Contact();

        // Nom du contact
        contact4.name = "James";

        // Numéro du contact
        contact4.phoneNumber = "0102878175";

        // Ajout du contact
        myContactsManager.addContact(contact4);

        // Recherche du contact

        Contact result = myContactsManager.searchContact("Moriarty");

        if (result != null){

            // Affiche le numéro du contact trouvé
            System.out.println(result.phoneNumber);

        }
        else {

            // Affiche le numéro du contact trouvé
            System.out.println("Le contact n'existe pas ");

        }


    }
}