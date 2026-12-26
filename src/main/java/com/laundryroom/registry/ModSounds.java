package com.laundryroom.registry;

import com.laundryroom.LaundryRoomMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.List;

public class ModSounds {
	public record RadioTrack(SoundEvent sound, String translationKey, int durationTicks, String baseName) {
		public RadioTrack(SoundEvent sound, String translationKey, int durationTicks) {
			this(sound, translationKey, durationTicks, translationKey);
		}
	}

	public static final SoundEvent STATION_ID_WMCM = register("radio.station_id_wmcm");
	public static final RadioTrack STATION_ID_TRACK = new RadioTrack(
		STATION_ID_WMCM,
		"radio.laundryroom.station_id_wmcm",
		170
	);

	public static final SoundEvent SONG_90S_COUNTRY = register("radio.song_90s_country");
	public static final SoundEvent SONG_90S_ALT = register("radio.song_90s_alt");
	public static final SoundEvent SONG_90S_RAP = register("radio.song_90s_rap");
	public static final SoundEvent SONG_80S_POP = register("radio.song_80s_pop");
	public static final SoundEvent SONG_80S_ROCK = register("radio.song_80s_rock");
	public static final SoundEvent SONG_70S_DISCO = register("radio.song_70s_disco");
	public static final SoundEvent SONG_60S_ROCK = register("radio.song_60s_rock");
	public static final SoundEvent SONG_50S_ROCK = register("radio.song_50s_rock");
	public static final SoundEvent SONG_40S_LOVE = register("radio.song_40s_love");
	public static final SoundEvent SONG_20S_JAZZ = register("radio.song_20s_jazz");
	public static final SoundEvent SONG_SEA_SHANTY = register("radio.song_sea_shanty");
	public static final SoundEvent SONG_POLKA = register("radio.song_polka");
	public static final SoundEvent SONG_REGGAE = register("radio.song_reggae");
	public static final SoundEvent SONG_2000S_EMO = register("radio.song_2000s_emo");
	public static final SoundEvent SONG_2000S_POPPUNK = register("radio.song_2000s_poppunk");
	public static final SoundEvent SONG_2010S_DUBSTEP = register("radio.song_2010s_dubstep");
	public static final SoundEvent SONG_BLUEGRASS = register("radio.song_bluegrass");
	public static final SoundEvent SONG_BOSSA_NOVA = register("radio.song_bossa_nova");
	public static final SoundEvent SONG_OPERA = register("radio.song_opera");
	public static final SoundEvent SONG_EURODANCE = register("radio.song_eurodance");
	public static final SoundEvent SONG_HAIR_METAL = register("radio.song_hair_metal");
	public static final SoundEvent SONG_LOFI = register("radio.song_lofi");
	public static final SoundEvent SONG_MARIACHI = register("radio.song_mariachi");
	public static final SoundEvent SONG_SYNTH_FUNK = register("radio.song_synth_funk");
	public static final SoundEvent SONG_80S_SYNTHWAVE = register("radio.song_80s_synthwave");

	public static final SoundEvent COMMERCIAL_DETERGENT = register("radio.commercial_detergent");
	public static final SoundEvent COMMERCIAL_VENDING = register("radio.commercial_vending");
	public static final SoundEvent COMMERCIAL_CART = register("radio.commercial_cart");
	public static final SoundEvent COMMERCIAL_WASHER = register("radio.commercial_washer");
	public static final SoundEvent COMMERCIAL_CHAIRS = register("radio.commercial_chairs");
	public static final SoundEvent COMMERCIAL_TABLES = register("radio.commercial_tables");
	public static final SoundEvent COMMERCIAL_SOCKS = register("radio.commercial_socks");
	public static final SoundEvent COMMERCIAL_CREEPER = register("radio.commercial_creeper");
	public static final SoundEvent COMMERCIAL_ANVIL = register("radio.commercial_anvil");
	public static final SoundEvent COMMERCIAL_WARRANTY = register("radio.commercial_warranty");
	public static final SoundEvent COMMERCIAL_MIDNIGHT = register("radio.commercial_midnight");
	public static final SoundEvent COMMERCIAL_SPONSOR = register("radio.commercial_sponsor");
	public static final SoundEvent COMMERCIAL_TV = register("radio.commercial_tv");
	public static final SoundEvent COMMERCIAL_RADIO = register("radio.commercial_radio");
	public static final SoundEvent COMMERCIAL_FOLDING = register("radio.commercial_folding");
	public static final SoundEvent COMMERCIAL_LOST_PANTS = register("radio.commercial_lost_pants");
	public static final SoundEvent COMMERCIAL_WEATHER = register("radio.commercial_weather");
	public static final SoundEvent COMMERCIAL_COUPON = register("radio.commercial_coupon");
	public static final SoundEvent COMMERCIAL_HEALTH = register("radio.commercial_health");
	public static final SoundEvent COMMERCIAL_LATE_NIGHT = register("radio.commercial_late_night");

	public static final SoundEvent SMART_1920S_JAZZ_WASHDAY_YOU_RASCAL_1 = register("smart.1920s_jazz_washday_you_rascal_1");
	public static final SoundEvent SMART_1920S_JAZZ_WASHDAY_YOU_RASCAL_2 = register("smart.1920s_jazz_washday_you_rascal_2");
	public static final SoundEvent SMART_1940S_SWING_THE_WASHERS_SECRET_1 = register("smart.1940s_swing_the_washers_secret_1");
	public static final SoundEvent SMART_1940S_SWING_THE_WASHERS_SECRET_2 = register("smart.1940s_swing_the_washers_secret_2");
	public static final SoundEvent SMART_1950S_ROCK_LAUNDRY_WHIRL_1 = register("smart.1950s_rock_laundry_whirl_1");
	public static final SoundEvent SMART_1950S_ROCK_LAUNDRY_WHIRL_2 = register("smart.1950s_rock_laundry_whirl_2");
	public static final SoundEvent SMART_1960S_GARAGE_LAUNDRY_DAY_FRESH_START_1 = register("smart.1960s_garage_laundry_day_fresh_start_1");
	public static final SoundEvent SMART_1960S_GARAGE_LAUNDRY_DAY_FRESH_START_2 = register("smart.1960s_garage_laundry_day_fresh_start_2");
	public static final SoundEvent SMART_1970S_DISCO_SPIN_CYCLE_1 = register("smart.1970s_disco_spin_cycle_1");
	public static final SoundEvent SMART_1970S_DISCO_SPIN_CYCLE_2 = register("smart.1970s_disco_spin_cycle_2");
	public static final SoundEvent SMART_1980S_ARENA_ROCK_KING_OF_THE_SPIN_CYCLE_1 = register("smart.1980s_arena_rock_king_of_the_spin_cycle_1");
	public static final SoundEvent SMART_1980S_ARENA_ROCK_KING_OF_THE_SPIN_CYCLE_2 = register("smart.1980s_arena_rock_king_of_the_spin_cycle_2");
	public static final SoundEvent SMART_1980S_SYNTHPOP_SPIN_CYCLE_1 = register("smart.1980s_synthpop_spin_cycle_1");
	public static final SoundEvent SMART_1980S_SYNTHPOP_SPIN_CYCLE_2 = register("smart.1980s_synthpop_spin_cycle_2");
	public static final SoundEvent SMART_1990S_COUNTRY_KING_OF_THE_LAUNDRY_1 = register("smart.1990s_country_king_of_the_laundry_1");
	public static final SoundEvent SMART_1990S_COUNTRY_KING_OF_THE_LAUNDRY_2 = register("smart.1990s_country_king_of_the_laundry_2");
	public static final SoundEvent SMART_1990S_GFUNK_SPIN_CYCLE_1 = register("smart.1990s_gfunk_spin_cycle_1");
	public static final SoundEvent SMART_1990S_GFUNK_SPIN_CYCLE_2 = register("smart.1990s_gfunk_spin_cycle_2");
	public static final SoundEvent SMART_1990S_GRUNGE_PROUD_OF_THIS_STAIN_1 = register("smart.1990s_grunge_proud_of_this_stain_1");
	public static final SoundEvent SMART_1990S_GRUNGE_PROUD_OF_THIS_STAIN_2 = register("smart.1990s_grunge_proud_of_this_stain_2");
	public static final SoundEvent SMART_2000S_HIPHOP_BOSS_OF_THE_HAMPER_1 = register("smart.2000s_hiphop_boss_of_the_hamper_1");
	public static final SoundEvent SMART_2000S_HIPHOP_BOSS_OF_THE_HAMPER_2 = register("smart.2000s_hiphop_boss_of_the_hamper_2");
	public static final SoundEvent SMART_2000S_POPPUNK_MORE_OR_LESS_1 = register("smart.2000s_poppunk_more_or_less_1");
	public static final SoundEvent SMART_2000S_POPPUNK_MORE_OR_LESS_2 = register("smart.2000s_poppunk_more_or_less_2");
	public static final SoundEvent SMART_2010S_ELECTROPOP_LAUNDRY_LEGENDARY_1 = register("smart.2010s_electropop_laundry_legendary_1");
	public static final SoundEvent SMART_2010S_ELECTROPOP_LAUNDRY_LEGENDARY_2 = register("smart.2010s_electropop_laundry_legendary_2");
	public static final SoundEvent SMART_2010S_INDIE_FOLK_MOUNTAINS_OUT_OF_TEES_1 = register("smart.2010s_indie_folk_mountains_out_of_tees_1");
	public static final SoundEvent SMART_2010S_INDIE_FOLK_MOUNTAINS_OUT_OF_TEES_2 = register("smart.2010s_indie_folk_mountains_out_of_tees_2");
	public static final SoundEvent SMART_2020S_NUDISCO_SPIN_CYCLE_1 = register("smart.2020s_nudisco_spin_cycle_1");
	public static final SoundEvent SMART_2020S_NUDISCO_SPIN_CYCLE_2 = register("smart.2020s_nudisco_spin_cycle_2");
	public static final SoundEvent SMART_2020S_TRAP_LAUNDRY_DAY_I_RUN_THE_SHOW_1 = register("smart.2020s_trap_laundry_day_i_run_the_show_1");
	public static final SoundEvent SMART_2020S_TRAP_LAUNDRY_DAY_I_RUN_THE_SHOW_2 = register("smart.2020s_trap_laundry_day_i_run_the_show_2");
	public static final SoundEvent SMART_AD_1940S_PINECONE_SCRUB_1 = register("smart.ad_1940s_pinecone_scrub_1");
	public static final SoundEvent SMART_AD_1940S_PINECONE_SCRUB_2 = register("smart.ad_1940s_pinecone_scrub_2");
	public static final SoundEvent SMART_AD_1950S_SUDSY_SAMS_1 = register("smart.ad_1950s_sudsy_sams_1");
	public static final SoundEvent SMART_AD_1950S_SUDSY_SAMS_2 = register("smart.ad_1950s_sudsy_sams_2");
	public static final SoundEvent SMART_AD_1980S_CLEAN_OUT_THE_LINT_TRAP_1 = register("smart.ad_1980s_clean_out_the_lint_trap_1");
	public static final SoundEvent SMART_AD_1980S_CLEAN_OUT_THE_LINT_TRAP_2 = register("smart.ad_1980s_clean_out_the_lint_trap_2");
	public static final SoundEvent SMART_AD_1980S_SPIN_CITY_SUDS_1 = register("smart.ad_1980s_spin_city_suds_1");
	public static final SoundEvent SMART_AD_1980S_SPIN_CITY_SUDS_2 = register("smart.ad_1980s_spin_city_suds_2");
	public static final SoundEvent SMART_AD_1990S_SPIN_CITY_LAUNDRY_1 = register("smart.ad_1990s_spin_city_laundry_1");
	public static final SoundEvent SMART_AD_1990S_SPIN_CITY_LAUNDRY_2 = register("smart.ad_1990s_spin_city_laundry_2");
	public static final SoundEvent SMART_AD_INDIE_WASH_AND_GO_1 = register("smart.ad_indie_wash_and_go_1");
	public static final SoundEvent SMART_AD_INDIE_WASH_AND_GO_2 = register("smart.ad_indie_wash_and_go_2");
	public static final SoundEvent SMART_CLASSICAL_OPERA_LAUNDRY_RIDICULOUS_AFFAIR_1 = register("smart.classical_opera_laundry_ridiculous_affair_1");
	public static final SoundEvent SMART_CLASSICAL_OPERA_LAUNDRY_RIDICULOUS_AFFAIR_2 = register("smart.classical_opera_laundry_ridiculous_affair_2");
	public static final SoundEvent SMART_ID_1970S_DISCO_SHU1011_1 = register("smart.id_1970s_disco_shu1011_1");
	public static final SoundEvent SMART_ID_1970S_DISCO_SHU1011_2 = register("smart.id_1970s_disco_shu1011_2");
	public static final SoundEvent SMART_ID_1980S_SYNTHPOP_SHU1011_1 = register("smart.id_1980s_synthpop_shu1011_1");
	public static final SoundEvent SMART_ID_1980S_SYNTHPOP_SHU1011_2 = register("smart.id_1980s_synthpop_shu1011_2");
	public static final SoundEvent SMART_ID_1990S_ALTROCK_SHU1011_1 = register("smart.id_1990s_altrock_shu1011_1");
	public static final SoundEvent SMART_ID_1990S_ALTROCK_SHU1011_2 = register("smart.id_1990s_altrock_shu1011_2");
	public static final SoundEvent SMART_ID_1990S_COUNTRY_SHU1011_1 = register("smart.id_1990s_country_shu1011_1");
	public static final SoundEvent SMART_ID_1990S_COUNTRY_SHU1011_2 = register("smart.id_1990s_country_shu1011_2");
	public static final SoundEvent SMART_SMOOTH_JAZZ_SPIN_CYCLE_SWEET_SURRENDER_1 = register("smart.smooth_jazz_spin_cycle_sweet_surrender_1");
	public static final SoundEvent SMART_SMOOTH_JAZZ_SPIN_CYCLE_SWEET_SURRENDER_2 = register("smart.smooth_jazz_spin_cycle_sweet_surrender_2");

	public static final List<RadioTrack> RADIO_SONGS = List.of(
		new RadioTrack(SONG_90S_COUNTRY, "radio.laundryroom.song_90s_country", 692),
		new RadioTrack(SONG_90S_ALT, "radio.laundryroom.song_90s_alt", 630),
		new RadioTrack(SONG_90S_RAP, "radio.laundryroom.song_90s_rap", 759),
		new RadioTrack(SONG_80S_POP, "radio.laundryroom.song_80s_pop", 630),
		new RadioTrack(SONG_80S_ROCK, "radio.laundryroom.song_80s_rock", 630),
		new RadioTrack(SONG_70S_DISCO, "radio.laundryroom.song_70s_disco", 638),
		new RadioTrack(SONG_60S_ROCK, "radio.laundryroom.song_60s_rock", 630),
		new RadioTrack(SONG_50S_ROCK, "radio.laundryroom.song_50s_rock", 631),
		new RadioTrack(SONG_40S_LOVE, "radio.laundryroom.song_40s_love", 630),
		new RadioTrack(SONG_20S_JAZZ, "radio.laundryroom.song_20s_jazz", 630),
		new RadioTrack(SONG_SEA_SHANTY, "radio.laundryroom.song_sea_shanty", 630),
		new RadioTrack(SONG_POLKA, "radio.laundryroom.song_polka", 734),
		new RadioTrack(SONG_REGGAE, "radio.laundryroom.song_reggae", 683),
		new RadioTrack(SONG_2000S_EMO, "radio.laundryroom.song_2000s_emo", 716),
		new RadioTrack(SONG_2000S_POPPUNK, "radio.laundryroom.song_2000s_poppunk", 685),
		new RadioTrack(SONG_2010S_DUBSTEP, "radio.laundryroom.song_2010s_dubstep", 729),
		new RadioTrack(SONG_BLUEGRASS, "radio.laundryroom.song_bluegrass", 653),
		new RadioTrack(SONG_BOSSA_NOVA, "radio.laundryroom.song_bossa_nova", 630),
		new RadioTrack(SONG_OPERA, "radio.laundryroom.song_opera", 791),
		new RadioTrack(SONG_EURODANCE, "radio.laundryroom.song_eurodance", 702),
		new RadioTrack(SONG_HAIR_METAL, "radio.laundryroom.song_hair_metal", 686),
		new RadioTrack(SONG_LOFI, "radio.laundryroom.song_lofi", 720),
		new RadioTrack(SONG_MARIACHI, "radio.laundryroom.song_mariachi", 673),
		new RadioTrack(SONG_SYNTH_FUNK, "radio.laundryroom.song_synth_funk", 710),
		new RadioTrack(SONG_80S_SYNTHWAVE, "radio.laundryroom.song_80s_synthwave", 722)
	);

	public static final List<RadioTrack> RADIO_COMMERCIALS = List.of(
		new RadioTrack(COMMERCIAL_DETERGENT, "radio.laundryroom.commercial_detergent", 328),
		new RadioTrack(COMMERCIAL_VENDING, "radio.laundryroom.commercial_vending", 300),
		new RadioTrack(COMMERCIAL_CART, "radio.laundryroom.commercial_cart", 319),
		new RadioTrack(COMMERCIAL_WASHER, "radio.laundryroom.commercial_washer", 308),
		new RadioTrack(COMMERCIAL_CHAIRS, "radio.laundryroom.commercial_chairs", 275),
		new RadioTrack(COMMERCIAL_TABLES, "radio.laundryroom.commercial_tables", 276),
		new RadioTrack(COMMERCIAL_SOCKS, "radio.laundryroom.commercial_socks", 279),
		new RadioTrack(COMMERCIAL_CREEPER, "radio.laundryroom.commercial_creeper", 291),
		new RadioTrack(COMMERCIAL_ANVIL, "radio.laundryroom.commercial_anvil", 288),
		new RadioTrack(COMMERCIAL_WARRANTY, "radio.laundryroom.commercial_warranty", 274),
		new RadioTrack(COMMERCIAL_MIDNIGHT, "radio.laundryroom.commercial_midnight", 270),
		new RadioTrack(COMMERCIAL_SPONSOR, "radio.laundryroom.commercial_sponsor", 277),
		new RadioTrack(COMMERCIAL_TV, "radio.laundryroom.commercial_tv", 276),
		new RadioTrack(COMMERCIAL_RADIO, "radio.laundryroom.commercial_radio", 270),
		new RadioTrack(COMMERCIAL_FOLDING, "radio.laundryroom.commercial_folding", 287),
		new RadioTrack(COMMERCIAL_LOST_PANTS, "radio.laundryroom.commercial_lost_pants", 225),
		new RadioTrack(COMMERCIAL_WEATHER, "radio.laundryroom.commercial_weather", 248),
		new RadioTrack(COMMERCIAL_COUPON, "radio.laundryroom.commercial_coupon", 227),
		new RadioTrack(COMMERCIAL_HEALTH, "radio.laundryroom.commercial_health", 275),
		new RadioTrack(COMMERCIAL_LATE_NIGHT, "radio.laundryroom.commercial_late_night", 242)
	);

	public static final List<RadioTrack> SMART_SONGS = List.of(
		new RadioTrack(SMART_1920S_JAZZ_WASHDAY_YOU_RASCAL_1, "radio.laundryroom.smart_1920s_jazz_washday_you_rascal_1", 3425, "1920s_jazz_washday_you_rascal"),
		new RadioTrack(SMART_1920S_JAZZ_WASHDAY_YOU_RASCAL_2, "radio.laundryroom.smart_1920s_jazz_washday_you_rascal_2", 3455, "1920s_jazz_washday_you_rascal"),
		new RadioTrack(SMART_1940S_SWING_THE_WASHERS_SECRET_1, "radio.laundryroom.smart_1940s_swing_the_washers_secret_1", 3935, "1940s_swing_the_washers_secret"),
		new RadioTrack(SMART_1940S_SWING_THE_WASHERS_SECRET_2, "radio.laundryroom.smart_1940s_swing_the_washers_secret_2", 3997, "1940s_swing_the_washers_secret"),
		new RadioTrack(SMART_1950S_ROCK_LAUNDRY_WHIRL_1, "radio.laundryroom.smart_1950s_rock_laundry_whirl_1", 2720, "1950s_rock_laundry_whirl"),
		new RadioTrack(SMART_1950S_ROCK_LAUNDRY_WHIRL_2, "radio.laundryroom.smart_1950s_rock_laundry_whirl_2", 2529, "1950s_rock_laundry_whirl"),
		new RadioTrack(SMART_1960S_GARAGE_LAUNDRY_DAY_FRESH_START_1, "radio.laundryroom.smart_1960s_garage_laundry_day_fresh_start_1", 3331, "1960s_garage_laundry_day_fresh_start"),
		new RadioTrack(SMART_1960S_GARAGE_LAUNDRY_DAY_FRESH_START_2, "radio.laundryroom.smart_1960s_garage_laundry_day_fresh_start_2", 3243, "1960s_garage_laundry_day_fresh_start"),
		new RadioTrack(SMART_1970S_DISCO_SPIN_CYCLE_1, "radio.laundryroom.smart_1970s_disco_spin_cycle_1", 3677, "1970s_disco_spin_cycle"),
		new RadioTrack(SMART_1970S_DISCO_SPIN_CYCLE_2, "radio.laundryroom.smart_1970s_disco_spin_cycle_2", 3934, "1970s_disco_spin_cycle"),
		new RadioTrack(SMART_1980S_ARENA_ROCK_KING_OF_THE_SPIN_CYCLE_1, "radio.laundryroom.smart_1980s_arena_rock_king_of_the_spin_cycle_1", 5181, "1980s_arena_rock_king_of_the_spin_cycle"),
		new RadioTrack(SMART_1980S_ARENA_ROCK_KING_OF_THE_SPIN_CYCLE_2, "radio.laundryroom.smart_1980s_arena_rock_king_of_the_spin_cycle_2", 5004, "1980s_arena_rock_king_of_the_spin_cycle"),
		new RadioTrack(SMART_1980S_SYNTHPOP_SPIN_CYCLE_1, "radio.laundryroom.smart_1980s_synthpop_spin_cycle_1", 3771, "1980s_synthpop_spin_cycle"),
		new RadioTrack(SMART_1980S_SYNTHPOP_SPIN_CYCLE_2, "radio.laundryroom.smart_1980s_synthpop_spin_cycle_2", 4019, "1980s_synthpop_spin_cycle"),
		new RadioTrack(SMART_1990S_COUNTRY_KING_OF_THE_LAUNDRY_1, "radio.laundryroom.smart_1990s_country_king_of_the_laundry_1", 3724, "1990s_country_king_of_the_laundry"),
		new RadioTrack(SMART_1990S_COUNTRY_KING_OF_THE_LAUNDRY_2, "radio.laundryroom.smart_1990s_country_king_of_the_laundry_2", 3948, "1990s_country_king_of_the_laundry"),
		new RadioTrack(SMART_1990S_GFUNK_SPIN_CYCLE_1, "radio.laundryroom.smart_1990s_gfunk_spin_cycle_1", 3573, "1990s_gfunk_spin_cycle"),
		new RadioTrack(SMART_1990S_GFUNK_SPIN_CYCLE_2, "radio.laundryroom.smart_1990s_gfunk_spin_cycle_2", 3772, "1990s_gfunk_spin_cycle"),
		new RadioTrack(SMART_1990S_GRUNGE_PROUD_OF_THIS_STAIN_1, "radio.laundryroom.smart_1990s_grunge_proud_of_this_stain_1", 4115, "1990s_grunge_proud_of_this_stain"),
		new RadioTrack(SMART_1990S_GRUNGE_PROUD_OF_THIS_STAIN_2, "radio.laundryroom.smart_1990s_grunge_proud_of_this_stain_2", 4370, "1990s_grunge_proud_of_this_stain"),
		new RadioTrack(SMART_2000S_HIPHOP_BOSS_OF_THE_HAMPER_1, "radio.laundryroom.smart_2000s_hiphop_boss_of_the_hamper_1", 3549, "2000s_hiphop_boss_of_the_hamper"),
		new RadioTrack(SMART_2000S_HIPHOP_BOSS_OF_THE_HAMPER_2, "radio.laundryroom.smart_2000s_hiphop_boss_of_the_hamper_2", 3185, "2000s_hiphop_boss_of_the_hamper"),
		new RadioTrack(SMART_2000S_POPPUNK_MORE_OR_LESS_1, "radio.laundryroom.smart_2000s_poppunk_more_or_less_1", 3454, "2000s_poppunk_more_or_less"),
		new RadioTrack(SMART_2000S_POPPUNK_MORE_OR_LESS_2, "radio.laundryroom.smart_2000s_poppunk_more_or_less_2", 3554, "2000s_poppunk_more_or_less"),
		new RadioTrack(SMART_2010S_ELECTROPOP_LAUNDRY_LEGENDARY_1, "radio.laundryroom.smart_2010s_electropop_laundry_legendary_1", 4334, "2010s_electropop_laundry_legendary"),
		new RadioTrack(SMART_2010S_ELECTROPOP_LAUNDRY_LEGENDARY_2, "radio.laundryroom.smart_2010s_electropop_laundry_legendary_2", 4337, "2010s_electropop_laundry_legendary"),
		new RadioTrack(SMART_2010S_INDIE_FOLK_MOUNTAINS_OUT_OF_TEES_1, "radio.laundryroom.smart_2010s_indie_folk_mountains_out_of_tees_1", 3409, "2010s_indie_folk_mountains_out_of_tees"),
		new RadioTrack(SMART_2010S_INDIE_FOLK_MOUNTAINS_OUT_OF_TEES_2, "radio.laundryroom.smart_2010s_indie_folk_mountains_out_of_tees_2", 3518, "2010s_indie_folk_mountains_out_of_tees"),
		new RadioTrack(SMART_2020S_NUDISCO_SPIN_CYCLE_1, "radio.laundryroom.smart_2020s_nudisco_spin_cycle_1", 4422, "2020s_nudisco_spin_cycle"),
		new RadioTrack(SMART_2020S_NUDISCO_SPIN_CYCLE_2, "radio.laundryroom.smart_2020s_nudisco_spin_cycle_2", 3678, "2020s_nudisco_spin_cycle"),
		new RadioTrack(SMART_2020S_TRAP_LAUNDRY_DAY_I_RUN_THE_SHOW_1, "radio.laundryroom.smart_2020s_trap_laundry_day_i_run_the_show_1", 3537, "2020s_trap_laundry_day_i_run_the_show"),
		new RadioTrack(SMART_2020S_TRAP_LAUNDRY_DAY_I_RUN_THE_SHOW_2, "radio.laundryroom.smart_2020s_trap_laundry_day_i_run_the_show_2", 3474, "2020s_trap_laundry_day_i_run_the_show"),
		new RadioTrack(SMART_CLASSICAL_OPERA_LAUNDRY_RIDICULOUS_AFFAIR_1, "radio.laundryroom.smart_classical_opera_laundry_ridiculous_affair_1", 3265, "classical_opera_laundry_ridiculous_affair"),
		new RadioTrack(SMART_CLASSICAL_OPERA_LAUNDRY_RIDICULOUS_AFFAIR_2, "radio.laundryroom.smart_classical_opera_laundry_ridiculous_affair_2", 3352, "classical_opera_laundry_ridiculous_affair"),
		new RadioTrack(SMART_SMOOTH_JAZZ_SPIN_CYCLE_SWEET_SURRENDER_1, "radio.laundryroom.smart_smooth_jazz_spin_cycle_sweet_surrender_1", 4947, "smooth_jazz_spin_cycle_sweet_surrender"),
		new RadioTrack(SMART_SMOOTH_JAZZ_SPIN_CYCLE_SWEET_SURRENDER_2, "radio.laundryroom.smart_smooth_jazz_spin_cycle_sweet_surrender_2", 4634, "smooth_jazz_spin_cycle_sweet_surrender")
	);

	public static final List<RadioTrack> SMART_COMMERCIALS = List.of(
		new RadioTrack(SMART_AD_1940S_PINECONE_SCRUB_1, "radio.laundryroom.smart_ad_1940s_pinecone_scrub_1", 753, "ad_1940s_pinecone_scrub"),
		new RadioTrack(SMART_AD_1940S_PINECONE_SCRUB_2, "radio.laundryroom.smart_ad_1940s_pinecone_scrub_2", 678, "ad_1940s_pinecone_scrub"),
		new RadioTrack(SMART_AD_1950S_SUDSY_SAMS_1, "radio.laundryroom.smart_ad_1950s_sudsy_sams_1", 1672, "ad_1950s_sudsy_sams"),
		new RadioTrack(SMART_AD_1950S_SUDSY_SAMS_2, "radio.laundryroom.smart_ad_1950s_sudsy_sams_2", 1690, "ad_1950s_sudsy_sams"),
		new RadioTrack(SMART_AD_1980S_CLEAN_OUT_THE_LINT_TRAP_1, "radio.laundryroom.smart_ad_1980s_clean_out_the_lint_trap_1", 2627, "ad_1980s_clean_out_the_lint_trap"),
		new RadioTrack(SMART_AD_1980S_CLEAN_OUT_THE_LINT_TRAP_2, "radio.laundryroom.smart_ad_1980s_clean_out_the_lint_trap_2", 2824, "ad_1980s_clean_out_the_lint_trap"),
		new RadioTrack(SMART_AD_1980S_SPIN_CITY_SUDS_1, "radio.laundryroom.smart_ad_1980s_spin_city_suds_1", 600, "ad_1980s_spin_city_suds"),
		new RadioTrack(SMART_AD_1980S_SPIN_CITY_SUDS_2, "radio.laundryroom.smart_ad_1980s_spin_city_suds_2", 696, "ad_1980s_spin_city_suds"),
		new RadioTrack(SMART_AD_1990S_SPIN_CITY_LAUNDRY_1, "radio.laundryroom.smart_ad_1990s_spin_city_laundry_1", 719, "ad_1990s_spin_city_laundry"),
		new RadioTrack(SMART_AD_1990S_SPIN_CITY_LAUNDRY_2, "radio.laundryroom.smart_ad_1990s_spin_city_laundry_2", 754, "ad_1990s_spin_city_laundry"),
		new RadioTrack(SMART_AD_INDIE_WASH_AND_GO_1, "radio.laundryroom.smart_ad_indie_wash_and_go_1", 1102, "ad_indie_wash_and_go"),
		new RadioTrack(SMART_AD_INDIE_WASH_AND_GO_2, "radio.laundryroom.smart_ad_indie_wash_and_go_2", 966, "ad_indie_wash_and_go")
	);

	public static final List<RadioTrack> SMART_STATION_IDS = List.of(
		new RadioTrack(SMART_ID_1970S_DISCO_SHU1011_1, "radio.laundryroom.smart_id_1970s_disco_shu1011_1", 328, "id_1970s_disco_shu1011"),
		new RadioTrack(SMART_ID_1970S_DISCO_SHU1011_2, "radio.laundryroom.smart_id_1970s_disco_shu1011_2", 322, "id_1970s_disco_shu1011"),
		new RadioTrack(SMART_ID_1980S_SYNTHPOP_SHU1011_1, "radio.laundryroom.smart_id_1980s_synthpop_shu1011_1", 423, "id_1980s_synthpop_shu1011"),
		new RadioTrack(SMART_ID_1980S_SYNTHPOP_SHU1011_2, "radio.laundryroom.smart_id_1980s_synthpop_shu1011_2", 431, "id_1980s_synthpop_shu1011"),
		new RadioTrack(SMART_ID_1990S_ALTROCK_SHU1011_1, "radio.laundryroom.smart_id_1990s_altrock_shu1011_1", 391, "id_1990s_altrock_shu1011"),
		new RadioTrack(SMART_ID_1990S_ALTROCK_SHU1011_2, "radio.laundryroom.smart_id_1990s_altrock_shu1011_2", 421, "id_1990s_altrock_shu1011"),
		new RadioTrack(SMART_ID_1990S_COUNTRY_SHU1011_1, "radio.laundryroom.smart_id_1990s_country_shu1011_1", 167, "id_1990s_country_shu1011"),
		new RadioTrack(SMART_ID_1990S_COUNTRY_SHU1011_2, "radio.laundryroom.smart_id_1990s_country_shu1011_2", 187, "id_1990s_country_shu1011")
	);

	private static SoundEvent register(String name) {
		Identifier id = LaundryRoomMod.id(name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}

	public static void register() {
	}
}
