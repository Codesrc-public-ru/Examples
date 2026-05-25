class GreetingPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.tasks.register("hello") {
            doLast {
                println("Hello from plugin")
            }
        }
    }
}