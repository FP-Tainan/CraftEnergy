package net.craftenergy.api;

/**
 * Condutor que não é um bloco: um fio entre dois conectores, ligado pela rede com
 * {@code GridTopology#links}. Esquenta como um cabo, mas o calor é dele, e não da posição
 * onde está anotado; ao queimar, o dono tira o condutor do mundo em {@link #burn()} (o bloco
 * da posição fica).
 */
public interface DetachedConductor extends EnergyConductor {
    /** Queimou por sobrecarga. Chamado no fim do tick da rede, na thread do servidor. */
    void burn();
}
