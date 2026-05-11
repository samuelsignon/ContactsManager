public class ContactsManager {

    // Tableau pour stocker les contacts
    Contact[] element = new Contact[5000];

    // Nombre de contacts ajoutés
    int contactExist = 0;

    // Ajouter un contact
    void addContact(Contact contact){

        // Met le contact dans le tableau
        element[contactExist] = contact;

        // Passe au prochain emplacement
        contactExist++;

    }

    // Chercher un contact par son nom
    Contact searchContact(String nomSearch){

        // Parcourt les contacts
        for (int i = 0; i < contactExist; i++){

            // Vérifie si le nom correspond
            if(element[i].name.equals(nomSearch)){

                // Retourne le contact trouvé
                return element[i];

            }

        }

        // Retourne rien si non trouvé
        return null;
    }

}