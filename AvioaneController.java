package ro.emanuel.controller;

import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.AvioaneDao;
import ro.emanuel.pojo.Avioane;


@Controller
public class AvioaneController {
	
	@GetMapping("/avioane")
	public ModelAndView detaliiAvioane(@RequestParam int id) throws ClassNotFoundException, SQLException {
	    ModelMap map = new ModelMap();
	    Avioane dbavioane = AvioaneDao.getAvioaneById(id);

	    if(dbavioane != null) {
	        map.put("x", dbavioane);
	        return new ModelAndView("avioane.jsp", map);
	    }

	    map.put("errMsg", "Avionul cu id " + id + " nu a fost gasit");
	    return new ModelAndView("error.jsp", map);
	}
	
	@GetMapping("/all")
	public ModelAndView allMese() throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		ArrayList<Avioane> mese=AvioaneDao.getAll();
		
		map.put("listaAvioane", mese);
		
		return new ModelAndView("lista.jsp",map);
	}
	
	
	
	
	@GetMapping("/create")
	public ModelAndView createAvioane(Model model) {
		Avioane m = new Avioane();
		model.addAttribute("obj", m);
		
		return new ModelAndView("create.jsp","model", model);
	}
	@PostMapping("/create")
	public ModelAndView createAvioane(@ModelAttribute Avioane x) throws ClassNotFoundException, SQLException {
		AvioaneDao.create(x);
		
	return new ModelAndView("redirect:/all");
	}
	
}