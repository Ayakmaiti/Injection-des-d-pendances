package net.kmaiti.dao;

public class DaoImpl implements IDao {
    @Override
    public double getData() {
        system.out.println("Version de base de donnée");
        double t;
        t = 34;
        return t;
    }
}
