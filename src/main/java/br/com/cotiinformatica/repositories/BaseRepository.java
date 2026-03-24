package br.com.cotiinformatica.repositories;

public abstract class BaseRepository <T> {

    /*
    metodo abstrato
     */
    public abstract int criar (T obj) throws Exception;
    //    public void criar () throws Exception {}
    //se não fosse abstrato teria que ter abre {}



}
