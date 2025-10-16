DROP TABLE IF EXISTS project_category;
DROP TABLE IF EXISTS material;
DROP TABLE IF EXISTS step;
DROP TABLE IF EXISTS catergory;
DROP TABLE IF EXISTS project;

CREATE TABLE project (
	project_id INT AUTO_INCREMENT NOT NULL,
	project_name VARCHAR(128) NOT NULL,
	estimated_hours DECIMAL(7, 2),
	actual_hours DECIMAL(7, 2),
	difficulty INT,
	notes TEXT,
	PRIMARY KEY(project_id)
);

CREATE TABLE category (
	category_id INT AUTO_INCREMENT NOT NULL,
	category_name VARCHAR(128) NOT NULL,
	PRIMARY KEY(category_id)
);

CREATE TABLE step (
	step_id INT AUTO_INCREMENT NOT NULL,
	project_id INT NOT NULL,
	step_text TEXT NOT NULL,
	step_order INT NOT NULL,
	PRIMARY KEY(step_id),
	FOREIGN KEY(project_id) REFERENCES project (project_id) ON DELETE CASCADE
);

CREATE TABLE material (
	material_id INT AUTO_INCREMENT NOT NULL,
	project_id INT NOT NULL,
	material_name VARCHAR(128) NOT NULL,
	num_required INT,
	cost DECIMAL(7, 2),
	PRIMARY KEY(material_id),
	FOREIGN KEY(project_id) REFERENCES project (project_id) ON DELETE CASCADE
);

CREATE TABLE project_category (
	project_id INT NOT NULL,
	category_id INT NOT NULL,
	FOREIGN KEY(project_id) REFERENCES (project) ON DELETE CASCADE,
	FOREIGN KEY(category_id) REFERENCES (category) ON DELETE CASCADE,
	UNIQUE KEY (project_id, catergory_id)
);

-- Add some data
insert into project (project_id, project_name, estimated_hours, actual_hours, difficulty, notes) values (20, 'Test Project', 4, 3, 2, 'This is a Test');
insert into material (project_id, material_name, num_required, cost) VALUES (20, 'Test Material', 1, 12.49), (20, 'Answer Material', 2, 612.49);
insert into step (project_id, step_text, step_order) VALUES (20, 'This is a Test Step', 1), (20, 'This is a another Test Step', 2);
insert into category (category_id, category_name) VALUES (222, 'Delete This Category'), (223, 'Delete This Category too');
insert into project_category (project_id, category_id) VALUES (20, 222), (20, 223);