package br.com.cotiinformatica.repositories;

public abstract class BaseRepository <T> {

    /*
    metodo abstrato
     */
    public abstract void criar (T obj) throws Exception;
    //    public void criar () throws Exception {}
    //se não fosse abstrato teria que ter abre {}



}
