import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

@Override
public void init() {
    AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
    context.register(AppConfig.class); 
    context.refresh();                 
    
    PostController controller = context.getBean(PostController.class);
    this.controller = controller;
}