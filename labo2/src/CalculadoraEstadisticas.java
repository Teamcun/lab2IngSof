
public class CalculadoraEstadisticas {
    public void p(double[] n) {
        double t = 0;
        for (double num : n) {
            t += num;
        }
        double m = t / n.length;
        System.out.println("Media: " + m);

        double v = 0;
        for (double num : n) {
            v += Math.pow(num - m, 2);
        }
        v = v / n.length;
        System.out.println("Varianza: " + v);

        double d = Math.sqrt(v);
        System.out.println("Desviación: " + d);
    }
}
