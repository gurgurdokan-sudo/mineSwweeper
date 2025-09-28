package Servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Bomb;
import model.Masu;
import model.MasuMakeLogic;
import model.OpenLogic;

/**
 * Servlet implementation class MineServlet
 */
@WebServlet("/MineServlet")
public class MineServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public MineServlet() {}
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Masu[][] masuMaps = (Masu[][]) session.getAttribute("masuMaps");
		//X,Y軸を取り出して生成
		int pushX = Integer.parseInt(request.getParameter("pushX"));
		int pushY = Integer.parseInt(request.getParameter("pushY"));
		System.out.println("[" + masuMaps==null + "]");
		if (masuMaps == null) {//初回はMapを生成してフォワードする
			System.out.println("----------------doGet execuse----------------");
			
			//初回時のX,Yによって生成されるように修正する　
			masuMaps = MasuMakeLogic.makeMasu(pushX,pushY);
			session.setAttribute("masuMaps", masuMaps);
			//
			System.out.println("[" + pushX + "," + pushY+ "]");
			OpenLogic.execuse(masuMaps, pushX, pushY);
			RequestDispatcher reDis = request.getRequestDispatcher("WEB-INF/mainGame.jsp");
			reDis.forward(request, response);
		} else if(masuMaps !=null){
			if(masuMaps[pushX][pushY] instanceof Bomb) {
				OpenLogic.execuse(masuMaps, pushX, pushY);
				RequestDispatcher reDis = request.getRequestDispatcher("WEB-INF/result.jsp");
				reDis.forward(request, response);
			}
			System.out.println("0[" + pushX + "," + pushY+ "]");
			OpenLogic.execuse(masuMaps, pushX, pushY);
			RequestDispatcher reDis = request.getRequestDispatcher("WEB-INF/mainGame.jsp");
			reDis.forward(request, response);
		}
		
	}
}
