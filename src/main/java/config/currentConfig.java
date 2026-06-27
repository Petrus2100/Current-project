package config;

public class currentConfig {
    private double usDollar = 5.21; 
    private double euro = 5.92;
    private double real = 1.00;
    private double ausDollar = 3.58;
    private double canDollar = 3.66;
    private double Yuan = 0.76;
    private double iene = 0.032;
    private double franco = 6.41;
    private double ukLibras = 6.83;
    
    public double getAusDollar() {
		return ausDollar;
	}

	public void setAusDollar(double ausDollar) {
		this.ausDollar = ausDollar;
	}

	public double getCanDollar() {
		return canDollar;
	}

	public void setCanDollar(double canDollar) {
		this.canDollar = canDollar;
	}

	public double getYuan() {
		return Yuan;
	}

	public void setYuan(double yuan) {
		Yuan = yuan;
	}

	public double getIene() {
		return iene;
	}

	public void setIene(double iene) {
		this.iene = iene;
	}

	public double getFranco() {
		return franco;
	}

	public void setFranco(double franco) {
		this.franco = franco;
	}

	public double getUkLibras() {
		return ukLibras;
	}

	public void setUkLibras(double ukLibras) {
		this.ukLibras = ukLibras;
	}

	public double getUsDollar() {
        return this.usDollar;
    }
    
    public void setUsDollar(double dolar) {
        this.usDollar = dolar;
    }
    
    public double getEuro() {
        return this.euro;
    }
    
    public void setEuro(double euro) {
        this.euro = euro;
    }
    
    public double getReal() {
        return this.real;
    }

    public void setReal(double real) {
        this.real = real;
    }
    
    public double converterReaisParaDolar(double valorEmReais) {
        if (this.usDollar <= 0) {
            throw new IllegalStateException("A cotação do dólar precisa ser definida e maior que zero.");
        }
        return valorEmReais / this.usDollar;
    }
}
