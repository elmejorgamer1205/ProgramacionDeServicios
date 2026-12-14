package Ejercicios.pasoporpuente;

class Puente {

    private static final int PESO_MAXIMO = 200;
    private static final int MAX_PERSONAS_TOTAL = 4;
    private static final int MAX_PERSONAS_SENTIDO = 3;

    private int peso = 0;
    private int personasNorteSur = 0;
    private int personasSurNorte = 0;

    public synchronized int getPeso() {
        return peso;
    }

    public synchronized int getTotalPersonas() {
        return personasNorteSur + personasSurNorte;
    }

    public synchronized int getPersonasNorteSur() {
        return personasNorteSur;
    }

    public synchronized int getPersonasSurNorte() {
        return personasSurNorte;
    }

    public synchronized boolean autorizacionPaso(Persona persona) {
        int totalActual = getTotalPersonas();
        boolean cabePeso = (this.peso + persona.getPeso()) <= PESO_MAXIMO;
        boolean cabeTotal = totalActual < MAX_PERSONAS_TOTAL;
        boolean cabeSentido = (persona.getSentido() == Sentido.NORTE_SUR)
                ? (this.personasNorteSur < MAX_PERSONAS_SENTIDO)
                : (this.personasSurNorte < MAX_PERSONAS_SENTIDO);

        if (cabePeso && cabeTotal && cabeSentido) {
            this.peso += persona.getPeso();
            if (persona.getSentido() == Sentido.NORTE_SUR) {
                this.personasNorteSur++;
            } else {
                this.personasSurNorte++;
            }
            return true;
        }
        return false;
    }

    public synchronized void terminaPaso(Persona persona) {
        this.peso -= persona.getPeso();
        if (persona.getSentido() == Sentido.NORTE_SUR) {
            this.personasNorteSur--;
        } else {
            this.personasSurNorte--;
        }
    }
}