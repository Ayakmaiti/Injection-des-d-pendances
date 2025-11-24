package net.kmaiti.métier;

import net.kmaiti.dao.IDao;

public class IMetierImpl implements IMetier {

     private IDao dao = null ; //


    @Override
    public double calcul() {

        double t = dao.getData();
        double res = t*12.PI/2 *Math.cos(t);
        return res;
    }
    public void setDao(IDao dao) {
        this.dao = dao;

    }
}
