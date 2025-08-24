package demo.project.mcp;

import java.util.List;

/*
  "name": "Arun Selvamani",
  "position": "Principal Engineer",
  "email": "arunselvamani@gmail.com",
  "linkedin": "https://www.linkedin.com/in/arunselvamani/",
  "location": "San Jose,Ca",
  "blog": [
    "https://2minsecurity.blogspot.com",
    "https://2minai.blogspot.com"
  ],
  "aboutme": "Engineer Dad Mountain Biker",
  "skills": [
    "java","python","spring","containers","kubernetes","akka","scala"
  ],
  "experience": "20+ years in software industry worked in top bay area companies",
  "projects": [
    {
      "company": "Qualys",
      "position": "Principal Engineer",
      "startdate": "Mar-2018",
      "enddate": "present",
      "description": "Kubernetes & Container Security Feature development - Continuous Assessment of Images for Vulnerability and Risk Assessment , Malware Analysis using Deep Learning , Tagging Support , Rescan Integration , SBOM\nhttps://www.qualys.com/apps/container-security/\nXDR (Extended Detection and Response )- Redesign Collection Framework . \nDesigned and Implemented API Gateway@Qualys"
    },
    {
      "company": "Cignex",
      "position": "Software Architect",
      "startdate": "Jun-2011",
      "enddate": "Mar-2018",
      "description": "Scan&Go Migration to .COM\nhttps://www.samsclub.com/sams/pagedetails/content.jsp?pageName=scan-and-go\nAccount Migration and Membership Service development for Pangaea\nTechnologies :\nSpring framework ,Kafka , Camel ,Cassandra , Oracle\n\nDCIM @ Equinix\nDesign and Development of DCIM \nTechnologies :\nPlay framework , Akka , Redis , Kafka , Storm ,Cassandra , Hadoop,node.js , OrientDB , Redis \n\nDesign and Development of PUE ( Power Usage Efficiency ).Re-architecture of existing model to get instantaneous readings from the Power Meters , by publishing data to Kafka and Processing using Storm topology\n\nTechnologies : Play framework , Akka , Kafka , Storm ,Cassandra , Hadoop\n\nCisco Networking Academy ( https://www.netacad.com/ ) part of NetSpace platform is corporate social group in Cisco. It's a Educational platform where people can learn online . \n\nRedesign NetAcad portlets to use REST API for read/write from Mongo . Re-architecture improves performance and is optimized for global data access . It's provisioned by distributed data access that are replicated globally.\n\nTechnologies : MongoDB , Spring , Spring MVC , Spring Data , Web Services , Oracle , Liferay\n\nCisco Networking Academy ( https://www.netacad.com/ ) part of NetSpace platform is corporate social group in Cisco. It's an online Educational platform . \n\nRefactored current NetAcad/Liferay build and deployment process using Maven and Jenkins\nBuilt pipeline using Docker/Vagrant container , and considerably reduced build/deploy effort\nTechnologies : Docker , Maven , Jenkins \n\nEngaged with Cisco–extendMedia to align the client’s requirements to their business needs. Implemented End-to-End solutions and successful delivery of high-end solutions for Cisco’s Clients\n\nTechnologies : Spring integration , Spring MVC , Web Services - SOAP /REST ,MongoDB , JBoss ESB, Workflows"
    }
  ],
  "education": "Bachelors of Engineering , Electronics and Instrumentation",
  "university": "Bharathiar University",
  "funfacts": "Arun sang a hindi song on stage eventhough he did not know that language",
  "famousquotes": ["I don't know what frightens me more, the power that crushes us, or our endless ability to endure it.",
  "If we can’t respect the way we earn it, money has no value. If we can’t use it ti make life better for our families and loved ones, money has no purpose",
  "Mistakes are always forgivable, if one has the courage to admit them."]
 */
public record Person(
        String name,
        String position,
        String email,
        String linkedin,
        String location,
        String professionalsummary,
        String technicalsummary,
        String[] technologies,
        String[] notableachievements,
        String careergoal,
        String aboutme,
        String[] blogs,
        String[] skills,
        String experience,
        List<Project> projects,
        String education,
        String university,
        List<Certificate> certifications,
        String[] softskills,
        String funfacts,
        String[] hobbies,
        String[] famousquotes,
        String personalnote
) {
}
