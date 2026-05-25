package teoria.gestiondemusica;

/**
 * Clase encargada de crear la colección de álbumes musicales.
 *
 * Esta clase funciona como una base de datos interna del programa. No se
 * utiliza base de datos externa, ya que la información está predefinida dentro
 * del código.
 *
 * Aquí se registran los álbumes, sus datos principales y sus canciones.
 *
 * El proyecto se está trabajando con arreglos, por eso: - Los álbumes se
 * guardan en un arreglo de tipo Album[]. - Las canciones de cada álbum se
 * guardan en arreglos de tipo Cancion[].
 */
public class DatosMusica {

    /**
     * Método que crea y devuelve todos los álbumes registrados en el sistema.
     *
     * Cada álbum contiene: - Ruta de portada. - Nombre del álbum. - Artista. -
     * Año. - Arreglo de canciones.
     *
     * @return arreglo con todos los álbumes registrados
     */
    public static Album[] obtenerAlbums() {

        Album[] albums = new Album[13];

        /*
         * Álbum 1: Lana Del Rey - Ultraviolence (Deluxe).
         *
         * Cada canción tiene:
         * - Título.
         * - Duración.
         * - Ruta del archivo MP3.
         *
         * Las canciones están dentro de:
         * /audio/ultraviolence/
         */
        albums[0] = new Album(
                "/img/album1.jpg",
                "Ultraviolence (Deluxe)",
                "Lana Del Rey",
                2014,
                new Cancion[]{
                    new Cancion("Cruel World", "6:39", "/audio/ultraviolence/cruel_world.mp3"),
                    new Cancion("Ultraviolence", "4:11", "/audio/ultraviolence/ultraviolence.mp3"),
                    new Cancion("Shades Of Cool", "5:42", "/audio/ultraviolence/shades_of_cool.mp3"),
                    new Cancion("Brooklyn Baby", "5:51", "/audio/ultraviolence/brooklyn_baby.mp3"),
                    new Cancion("West Coast", "4:16", "/audio/ultraviolence/west_coast.mp3"),
                    new Cancion("Sad Girl", "5:17", "/audio/ultraviolence/sad_girl.mp3"),
                    new Cancion("Pretty When You Cry", "3:54", "/audio/ultraviolence/pretty_when_you_cry.mp3"),
                    new Cancion("Money Power Glory", "4:30", "/audio/ultraviolence/money_power_glory.mp3"),
                    new Cancion("Fucked My Way Up To The Top", "3:32", "/audio/ultraviolence/fucked_my_way_up_to_the_top.mp3"),
                    new Cancion("Old Money", "4:31", "/audio/ultraviolence/old_money.mp3"),
                    new Cancion("The Other Woman", "3:01", "/audio/ultraviolence/the_other_woman.mp3"),
                    new Cancion("Black Beauty", "5:14", "/audio/ultraviolence/black_beauty.mp3"),
                    new Cancion("Guns And Roses", "4:30", "/audio/ultraviolence/guns_and_roses.mp3"),
                    new Cancion("Florida Kilos", "4:16", "/audio/ultraviolence/florida_kilos.mp3")
                }
        );

        /*
         * Álbum 2: TWICE - Summer Nights.
         */
        albums[1] = new Album(
                "/img/album2.jpg",
                "Summer Nights",
                "TWICE",
                2018,
                new Cancion[]{
                    new Cancion("Dance The Night Away", "3:00", "/audio/summer_nights/dance_the_night_away.mp3"),
                    new Cancion("CHILLAX", "3:06", "/audio/summer_nights/chillax.mp3"),
                    new Cancion("Shot Thru The Heart", "3:25", "/audio/summer_nights/shot_thru_the_heart.mp3"),
                    new Cancion("What Is Love?", "3:28", "/audio/summer_nights/what_is_love.mp3"),
                    new Cancion("SWEET TALKER", "3:27", "/audio/summer_nights/sweet_talker.mp3"),
                    new Cancion("HO!", "3:08", "/audio/summer_nights/ho.mp3"),
                    new Cancion("DEJAVU", "3:16", "/audio/summer_nights/dejavu.mp3"),
                    new Cancion("SAY YES", "3:02", "/audio/summer_nights/say_yes.mp3"),
                    new Cancion("STUCK", "3:35", "/audio/summer_nights/stuck.mp3")
                }
        );

        /*
         * Álbum 3: Bruno Mars - The Romantic.
         */
        albums[2] = new Album(
                "/img/album3.jpg",
                "The Romantic",
                "Bruno Mars",
                2026,
                new Cancion[]{
                    new Cancion("Risk It All", "3:24", "/audio/the_romantic/risk_it_all.mp3"),
                    new Cancion("Cha Cha Cha", "3:56", "/audio/the_romantic/cha_cha_cha.mp3"),
                    new Cancion("I Just Might", "3:33", "/audio/the_romantic/i_just_might.mp3"),
                    new Cancion("God Was Showing Off", "3:31", "/audio/the_romantic/god_was_showing_off.mp3"),
                    new Cancion("Why You Wanna Fight?", "4:14", "/audio/the_romantic/why_you_wanna_fight.mp3"),
                    new Cancion("On My Soul", "2:54", "/audio/the_romantic/on_my_soul.mp3"),
                    new Cancion("Something Serious", "2:46", "/audio/the_romantic/something_serious.mp3"),
                    new Cancion("Nothing Left", "3:34", "/audio/the_romantic/nothing_left.mp3"),
                    new Cancion("Dance With Me", "3:39", "/audio/the_romantic/dance_with_me.mp3")
                }
        );

        /*
         * Álbum 4: Paulo Londra - Back To The Game.
         */
        albums[3] = new Album(
                "/img/album4.jpg",
                "Back To The Game",
                "Paulo Londra",
                2022,
                new Cancion[]{
                    new Cancion("Chango", "2:35", "/audio/back_to_the_game/chango.mp3"),
                    new Cancion("Plan A", "2:58", "/audio/back_to_the_game/plan_a.mp3"),
                    new Cancion("Party En El Barrio", "4:02", "/audio/back_to_the_game/party_en_el_barrio.mp3"),
                    new Cancion("Luces", "2:52", "/audio/back_to_the_game/luces.mp3"),
                    new Cancion("Por Deporte", "2:49", "/audio/back_to_the_game/por_deporte.mp3"),
                    new Cancion("Noche De Novela", "3:34", "/audio/back_to_the_game/noche_de_novela.mp3"),
                    new Cancion("Nublado", "2:57", "/audio/back_to_the_game/Nublado.mp3"),
                    new Cancion("A Veces", "3:18", "/audio/back_to_the_game/a_veces.mp3"),
                    new Cancion("Cansado", "3:01", "/audio/back_to_the_game/cansado.mp3"),
                    new Cancion("Tenso", "2:50", "/audio/back_to_the_game/tenso.mp3"),
                    new Cancion("Ella", "3:33", "/audio/back_to_the_game/Ella.mp3"),
                    new Cancion("Julieta", "3:33", "/audio/back_to_the_game/julieta.mp3"),
                    new Cancion("Ojalá", "2:45", "/audio/back_to_the_game/ojala.mp3"),
                    new Cancion("Necio", "3:45", "/audio/back_to_the_game/necio.mp3"),
                    new Cancion("Chance", "3:24", "/audio/back_to_the_game/chance.mp3"),
                    new Cancion("Toc Toc", "2:37", "/audio/back_to_the_game/toc_toc.mp3")
                }
        );

        /*
         * Álbum 5: Charlie Puth - Voicenotes.
         */
        albums[4] = new Album(
                "/img/album5.jpg",
                "Voicenotes",
                "Charlie Puth",
                2018,
                new Cancion[]{
                    new Cancion("The Way I Am", "3:15", "/audio/voicenotes/the_way_i_am.mp3"),
                    new Cancion("Attention", "3:31", "/audio/voicenotes/attention.mp3"),
                    new Cancion("LA Girls", "3:17", "/audio/voicenotes/la_girls.mp3"),
                    new Cancion("How Long", "3:18", "/audio/voicenotes/how_long.mp3"),
                    new Cancion("Done For Me", "3:00", "/audio/voicenotes/done_for_me.mp3"),
                    new Cancion("Patient", "3:10", "/audio/voicenotes/patient.mp3"),
                    new Cancion("If You Leave Me Now", "4:02", "/audio/voicenotes/if_you_leave_me_now.mp3"),
                    new Cancion("BOY", "4:23", "/audio/voicenotes/boy.mp3"),
                    new Cancion("Slow It Down", "3:10", "/audio/voicenotes/slow_it_down.mp3"),
                    new Cancion("Change", "3:37", "/audio/voicenotes/change.mp3"),
                    new Cancion("Somebody Told Me", "3:36", "/audio/voicenotes/somebody_told_me.mp3"),
                    new Cancion("Empty Cups", "2:51", "/audio/voicenotes/empty_cups.mp3"),
                    new Cancion("Through It All", "3:26", "/audio/voicenotes/through_it_all.mp3")
                }
        );

        /*
         * Álbum 6: HUMBE - ESENCIA.
         */
        albums[5] = new Album(
                "/img/album6.jpg",
                "ESENCIA",
                "HUMBE",
                2023,
                new Cancion[]{
                    new Cancion("mamá", "3:30", "/audio/esencia/mama.mp3"),
                    new Cancion("MANADA", "4:30", "/audio/esencia/manada.mp3"),
                    new Cancion("TU VALOR", "3:00", "/audio/esencia/tu_valor.mp3"),
                    new Cancion("17", "3:39", "/audio/esencia/17.mp3"),
                    new Cancion("sanvalentín:(", "4:02", "/audio/esencia/sanvalentin.mp3"),
                    new Cancion("ESENCIA", "5:05", "/audio/esencia/esencia.mp3"),
                    new Cancion("para siempre ep2", "3:59", "/audio/esencia/para_siempre_ep2.mp3"),
                    new Cancion("Te Lo Prometo", "4:09", "/audio/esencia/te_lo_prometo.mp3"),
                    new Cancion("TSQ", "2:58", "/audio/esencia/tsq.mp3"),
                    new Cancion("LO LOGRÉ", "3:00", "/audio/esencia/lo_logre.mp3"),
                    new Cancion("serotonina", "3:42", "/audio/esencia/serotonina.mp3")
                }
        );

        /*
         * Álbum 7: BLACKPINK - THE ALBUM.
         */
        albums[6] = new Album(
                "/img/album7.jpg",
                "THE ALBUM",
                "BLACKPINK",
                2020,
                new Cancion[]{
                    new Cancion("How You Like That", "3:01", "/audio/the_album/how_you_like_that.mp3"),
                    new Cancion("Ice Cream", "2:55", "/audio/the_album/ice_cream.mp3"),
                    new Cancion("Pretty Savage", "3:19", "/audio/the_album/pretty_savage.mp3"),
                    new Cancion("Bet You Wanna", "2:39", "/audio/the_album/bet_you_wanna.mp3"),
                    new Cancion("Lovesick Girls", "3:12", "/audio/the_album/lovesick_girls.mp3"),
                    new Cancion("Crazy Over You", "2:41", "/audio/the_album/crazy_over_you.mp3"),
                    new Cancion("Love To Hate Me", "2:49", "/audio/the_album/love_to_hate_me.mp3"),
                    new Cancion("You Never Know", "3:49", "/audio/the_album/you_never_know.mp3")
                }
        );

        /*
         * Álbum 8: Milo j - La Vida Era Más Corta.
         */
        albums[7] = new Album(
                "/img/album8.jpg",
                "La Vida Era Más Corta",
                "Milo j",
                2025,
                new Cancion[]{
                    new Cancion("Bajo De La Piel", "2:48", "/audio/la_vida_era_mas_corta/bajo_de_la_piel.mp3"),
                    new Cancion("Niño", "3:30", "/audio/la_vida_era_mas_corta/nino.mp3"),
                    new Cancion("Gil", "3:53", "/audio/la_vida_era_mas_corta/gil.mp3"),
                    new Cancion("Ama De Mi Sol", "2:56", "/audio/la_vida_era_mas_corta/ama_de_mi_sol.mp3"),
                    new Cancion("Solifican12", "2:47", "/audio/la_vida_era_mas_corta/solifican12.mp3"),
                    new Cancion("Lucia", "3:09", "/audio/la_vida_era_mas_corta/lucia.mp3"),
                    new Cancion("MmmM", "3:33", "/audio/la_vida_era_mas_corta/mmmm.mp3"),
                    new Cancion("Llora Llora", "4:03", "/audio/la_vida_era_mas_corta/llora_llora.mp3"),
                    new Cancion("Recordé", "2:59", "/audio/la_vida_era_mas_corta/recorde.mp3"),
                    new Cancion("Cuando El Agua Hirviendo", "2:56", "/audio/la_vida_era_mas_corta/cuando_el_agua_hirviendo.mp3"),
                    new Cancion("La Vida Era Más Corta", "3:15", "/audio/la_vida_era_mas_corta/la_vida_era_mas_corta.mp3"),
                    new Cancion("Radamel", "1:22", "/audio/la_vida_era_mas_corta/radamel.mp3"),
                    new Cancion("El Invisible", "3:23", "/audio/la_vida_era_mas_corta/el_invisible.mp3"),
                    new Cancion("Luciérnagas", "3:06", "/audio/la_vida_era_mas_corta/luciernagas.mp3"),
                    new Cancion("Jangadero", "4:30", "/audio/la_vida_era_mas_corta/jangadero.mp3")
                }
        );

        /*
         * Álbum 9: Jósean Log - Háblate de Mí.
         */
        albums[8] = new Album(
                "/img/album9.jpg",
                "Háblate de Mí",
                "Jósean Log",
                2016,
                new Cancion[]{
                    new Cancion("Chachachá", "3:36", "/audio/hablate_de_mi/chachacha.mp3"),
                    new Cancion("Beso", "3:31", "/audio/hablate_de_mi/beso.mp3"),
                    new Cancion("Doma", "3:08", "/audio/hablate_de_mi/doma.mp3"),
                    new Cancion("Tierra", "3:02", "/audio/hablate_de_mi/tierra.mp3"),
                    new Cancion("La Luna", "4:03", "/audio/hablate_de_mi/la_luna.mp3")
                }
        );

        /*
         * Álbum 10: BTS - Love Yourself 承 'Her'.
         */
        albums[9] = new Album(
                "/img/album10.jpg",
                "Love Yourself 承 'Her'",
                "BTS",
                2017,
                new Cancion[]{
                    new Cancion("Intro: Serendipity", "2:20", "/audio/love_yourself_her/intro_serendipity.mp3"),
                    new Cancion("DNA", "3:43", "/audio/love_yourself_her/dna.mp3"),
                    new Cancion("Best Of Me", "3:47", "/audio/love_yourself_her/best_of_me.mp3"),
                    new Cancion("dimple", "3:16", "/audio/love_yourself_her/dimple.mp3"),
                    new Cancion("Pied Piper", "4:05", "/audio/love_yourself_her/pied_piper.mp3"),
                    new Cancion("Skit: Billboard Music Awards Speech", "1:47", "/audio/love_yourself_her/skit_billboard_music_awards_speech.mp3"),
                    new Cancion("Mic Drop", "3:58", "/audio/love_yourself_her/mic_drop.mp3"),
                    new Cancion("Go Go", "3:55", "/audio/love_yourself_her/go_go.mp3"),
                    new Cancion("Outro: Her", "3:48", "/audio/love_yourself_her/outro_her.mp3")
                }
        );

        /*
         * Álbum 11: Ariana Grande - thank u, next.
         */
        albums[10] = new Album(
                "/img/album11.jpg",
                "thank u, next",
                "Ariana Grande",
                2019,
                new Cancion[]{
                    new Cancion("imagine", "3:32", "/audio/thank_u_next/imagine.mp3"),
                    new Cancion("needy", "2:51", "/audio/thank_u_next/needy.mp3"),
                    new Cancion("NASA", "3:02", "/audio/thank_u_next/nasa.mp3"),
                    new Cancion("bloodline", "3:36", "/audio/thank_u_next/bloodline.mp3"),
                    new Cancion("fake smile", "3:29", "/audio/thank_u_next/fake_smile.mp3"),
                    new Cancion("bad idea", "4:27", "/audio/thank_u_next/bad_idea.mp3"),
                    new Cancion("make up", "2:20", "/audio/thank_u_next/make_up.mp3"),
                    new Cancion("ghostin", "4:31", "/audio/thank_u_next/ghostin.mp3"),
                    new Cancion("in my head", "3:43", "/audio/thank_u_next/in_my_head.mp3"),
                    new Cancion("7 rings", "2:58", "/audio/thank_u_next/7_rings.mp3"),
                    new Cancion("thank u, next", "3:27", "/audio/thank_u_next/thank_u_next.mp3"),
                    new Cancion("break up with your girlfriend, i'm bored", "3:10", "/audio/thank_u_next/break_up_with_your_girlfriend.mp3")
                }
        );

        /*
         * Álbum 12: Mon Laferte - Mon Laferte (Vol.1).
         */
        albums[11] = new Album(
                "/img/album12.jpg",
                "Mon Laferte (Vol.1)",
                "Mon Laferte",
                2015,
                new Cancion[]{
                    new Cancion("Tormento", "4:36", "/audio/mon_laferte_vol1/tormento.mp3"),
                    new Cancion("El Cristal", "3:01", "/audio/mon_laferte_vol1/el_cristal.mp3"),
                    new Cancion("El Diablo", "4:03", "/audio/mon_laferte_vol1/el_diablo.mp3"),
                    new Cancion("La Visita", "3:47", "/audio/mon_laferte_vol1/la_visita.mp3"),
                    new Cancion("Amor Completo", "4:01", "/audio/mon_laferte_vol1/amor_completo.mp3"),
                    new Cancion("Un Alma En Pena", "2:22", "/audio/mon_laferte_vol1/un_alma_en_pena.mp3"),
                    new Cancion("Tu Falta De Querer", "4:38", "/audio/mon_laferte_vol1/tu_falta_de_querer.mp3"),
                    new Cancion("Salvador", "3:22", "/audio/mon_laferte_vol1/salvador.mp3"),
                    new Cancion("Si Tú Me Quisieras", "3:22", "/audio/mon_laferte_vol1/si_tu_me_quisieras.mp3"),
                    new Cancion("Malagradecido", "3:07", "/audio/mon_laferte_vol1/malagradecido.mp3"),
                    new Cancion("La Noche Del Día Que Llovió En Verano", "0:56", "/audio/mon_laferte_vol1/la_noche_del_dia_que_lluvio_en_verano.mp3")
                }
        );

        /*
         * Álbum 13: Michael Jackson - Thriller.
         */
        albums[12] = new Album(
                "/img/album13.jpg",
                "Thriller",
                "Michael Jackson",
                1982,
                new Cancion[]{
                    new Cancion("Wanna Be Startin' Somethin'", "6:03", "/audio/thriller/wanna_be_startin_somethin.mp3"),
                    new Cancion("Baby Be Mine", "4:20", "/audio/thriller/baby_be_mine.mp3"),
                    new Cancion("The Girl Is Mine", "3:42", "/audio/thriller/the_girl_is_mine.mp3"),
                    new Cancion("Thriller", "5:58", "/audio/thriller/thriller.mp3"),
                    new Cancion("Beat It", "4:18", "/audio/thriller/beat_it.mp3"),
                    new Cancion("Billie Jean", "4:53", "/audio/thriller/billie_jean.mp3"),
                    new Cancion("Human Nature", "4:05", "/audio/thriller/human_nature.mp3"),
                    new Cancion("P.Y.T. (Pretty Young Thing)", "3:58", "/audio/thriller/pyt.mp3"),
                    new Cancion("The Lady in My Life", "4:58", "/audio/thriller/the_lady_in_my_life.mp3")
                }
        );

        /*
         * Se devuelve el arreglo completo de álbumes.
         */
        return albums;
    }
}
