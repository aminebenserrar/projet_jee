package ma.emsi.jee.dao;

import java.util.List;

import ma.emsi.jee.model.Utilisateur;

public class UtilisateurDAO {
    public Utilisateur valider(String login, String password) {
        try {
            return JPAUtil.execute(em -> {
                @SuppressWarnings("unchecked")
                List<Object[]> rows = em.createNativeQuery(
                        "SELECT id, login, password, role FROM Utilisateur WHERE login = ? AND password = ?")
                    .setParameter(1, login)
                    .setParameter(2, password)
                    .getResultList();

                if (rows.isEmpty()) {
                    return null;
                }

                Object[] row = rows.get(0);
                Utilisateur user = new Utilisateur();
                user.setId(((Number) row[0]).intValue());
                user.setLogin((String) row[1]);
                user.setPassword((String) row[2]);
                user.setRole((String) row[3]);
                return user;
            });
        } catch (RuntimeException e) {
            return null;
        }
    }
}
