package patterns.structural.proxy.documents;

import java.util.ArrayList;

public class DocumentProxy implements Document{

    private Document document;
    private ArrayList<Role> mustHaveRoles = new ArrayList<>();

    public DocumentProxy(Document document  ) {
        this.document = document;
    }

    @Override
    public void displayContent(User user) {

        if(!this.mustHaveRoles.contains(user.getRole())){
            System.out.println("Acceso denegado. " + user.getName() + " no tienes permisos suficientes para ver este documento.");
            return;
        }

        document.displayContent(user);
    }

    public void addRole(Role role) {
        this.mustHaveRoles.add(role);
    }

    public void addRoles(ArrayList<Role> mustHaveRoles) {
        this.mustHaveRoles = mustHaveRoles;
    }
}
