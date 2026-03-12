class Pokemon {
	
	public int id;
	public String nombre_pkm;
	public String[] tipos;
	public double HP;
	public int LVL;
	
	public void consumirVida(int cantidad){
	HP = HP - cantidad;
	}
	public void recargarVida(int cantidad){
	HP = HP + cantidad;
	}
	
	public double obtenerVida(){
	return HP;
}
	public String[] obtenerTipos(){
	return tipos;
}

}
public class Principal {

	public static void main(String[] args) {

	Pokemon p1 = new Pokemon();
	p1.id = 257;
	p1.nombre_pkm = "Blaziken";
	p1.tipos = new String[]{"Fuego","Lucha"};
	p1.HP = 80;
	p1.LVL = 36;

	Pokemon p2 = new Pokemon();
	p2.id = 9;
	p2.nombre_pkm = "Blastoise";
	p2.tipos = new String[]{"Agua"};
	p2.HP = 90;
	p2.LVL = 36;
	}
}