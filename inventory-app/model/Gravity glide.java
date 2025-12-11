import java.util.*;
public class Gravity glide {
    static class Slide {
        int x1, y1, x2, y2;
        Slide(int a, int b, int c, int d) {x1=a; y1=b; x2=c; y2=d;}
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Slide> slides = new ArrayList<>();
        for(int i=0;i<n;i++){
            slides.add(new Slide(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }
        int sx = sc.nextInt(), sy = sc.nextInt(), energy = sc.nextInt();
        while(true){
            Slide s = findSlide(slides, sx, sy);
            if(s==null){
                int nx = sx;
                int ny = sy-1;
                if(ny<=0){System.out.println(nx+" "+0);return;}
                sx = nx; sy = ny;
                energy--;
                if(energy<=0){System.out.println(sx+" "+sy);return;}
            } else {
                int dx = s.x2 - s.x1;
                int dy = s.y2 - s.y1;
                int nx = (sx==s.x1 && sy==s.y1)? s.x2 : s.x1;
                int ny = (sx==s.x1 && sy==s.y1)? s.y2 : s.y1;
                int dist = Math.abs(dx);
                if(energy<dist){System.out.println(sx+" "+sy);return;}
                energy -= dist;
                sx = nx; sy = ny;
            }
        }
    }
    static Slide findSlide(List<Slide> slides, int x, int y){
        for(Slide s: slides){
            if((s.x1==x && s.y1==y) || (s.x2==x && s.y2==y))
                return s;
        }
        return null;
    }
}
