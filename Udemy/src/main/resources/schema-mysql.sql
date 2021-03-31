drop table if exists videojuego;

create table videojuego (
    id int primary key auto_increment,
    nombre varchar(200) not null,
    descripcion varchar(3000),
    imagen_url varchar(500)
);

insert into videojuego (nombre, descripcion, imagen_url) values
('Borderlands 3', 'A Mayhem fueled thrill ride: Stop the fanatical calypso twins from uniting the bandit clans and claiming the galaxy\'s ultimate power; only you, a thrill seeking vault hunter, have the arsenal and allies to take them down.', 'https://images-na.ssl-images-amazon.com/images/I/81uQg7LaSgL._AC_SL1500_.jpg'),
('Ghost Recon Breakpoint', 'Put yourself in the shoes of a Spec Ops soldier stranded behind enemy lines as you explore the massive open world.', 'https://images-na.ssl-images-amazon.com/images/I/81csl527efL._AC_SL1269_.jpg'),
('FIFA 20', 'This year FIFA 20 brings two sides of The World’s Game to life, the prestige of the professional stage and an all new authentic street soccer experience in EA SPORTS VOLTA.', 'https://images-na.ssl-images-amazon.com/images/I/61UuGXhNqdL._AC_SL1000_.jpg'),
('Marvel\'s Spider-Man', 'Marvel\'s Spider man features the acrobatic abilities, improvisation and Web slinging that the wall crawler is famous for, while also introducing elements never before seen in a Spider man game.', 'https://images-na.ssl-images-amazon.com/images/I/814tECNqHBL._SL1500_.jpg'),
('Call of Duty: Modern Warfare', 'In the visceral and dramatic single-player story campaign, the stakes have never been higher as players take on the role of lethal Tier One operators in a heart-racing saga that will affect the global balance of power.', 'https://images-na.ssl-images-amazon.com/images/I/71loXIx6g%2BL._AC_SL1500_.jpg'),
('NBA 2K20', 'Best in class graphics & gameplay, groundbreaking game modes, and unparalleled player control and customization.', 'https://images-na.ssl-images-amazon.com/images/I/81fkPmPf3XL._AC_SL1500_.jpg'),
('Mortal Kombat 11', 'The all new Custom Character Variations give you unprecedented control to customize the fighters and make them your own.', 'https://images-na.ssl-images-amazon.com/images/I/71qwExpwFkL._AC_SL1500_.jpg'),
('Resident Evil 3', 'Experience another perspective of the once-vibrant City''s nightmarish outbreak of the tvirus, a biological weapon developed by Umbrella Corporation. Jill''s struggle for survival takes her from the outbreak, and overlaps with the events in Resident Evil 2.', 'https://images-na.ssl-images-amazon.com/images/I/81MDN6aWyZL._AC_SL1500_.jpg');
