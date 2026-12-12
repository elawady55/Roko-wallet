package com.ivy.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.colors.dynamicContrast
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import com.ivy.ui.component.ItemIconS

/** Material3 sheet with every item icon in sections; Save passes the picked icon to [onIconChosen]. */
@Suppress("MagicNumber", "ParameterNaming")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChooseIconModal(
    visible: Boolean,
    initialIcon: String?,
    color: Color,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onIconChosen: (String?) -> Unit,
) {
    if (!visible) return
    var selectedIcon by remember(initialIcon) { mutableStateOf(initialIcon) }
    val icons = remember { ivyIcons() }
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = dismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = stringResource(R.string.choose_icon),
            style = MaterialTheme.typography.titleLarge,
        )
        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.7f),
            columns = GridCells.Adaptive(minSize = 56.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                items = icons,
                span = { if (it is IconPickerSection) GridItemSpan(maxLineSpan) else GridItemSpan(1) },
            ) { item ->
                when (item) {
                    is IconPickerSection -> SectionHeader(title = item.title)
                    is String -> IconCell(icon = item, selected = item == selectedIcon, color = color) {
                        selectedIcon = item
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = dismiss) {
                Text(stringResource(android.R.string.cancel))
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier.testTag("choose_icon_save"),
                onClick = {
                    onIconChosen(selectedIcon)
                    dismiss()
                },
            ) {
                Text(stringResource(R.string.save))
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Row(
        modifier = Modifier.padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f))
        Text(
            modifier = Modifier.padding(horizontal = 16.dp),
            text = title,
            style = MaterialTheme.typography.titleMedium,
        )
        HorizontalDivider(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun IconCell(
    icon: String,
    selected: Boolean,
    color: Color,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .size(56.dp)
            .testTag(icon),
        selected = selected,
        onClick = onClick,
        shape = CircleShape,
        color = if (selected) color else Color.Transparent,
        border = BorderStroke(2.dp, if (selected) color else MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Box(contentAlignment = Alignment.Center) {
            ItemIconS(
                iconName = icon,
                tint = if (selected) color.dynamicContrast() else MaterialTheme.colorScheme.inverseSurface,
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletPreview {
        ChooseIconModal(
            visible = true,
            initialIcon = "account",
            color = Color.Magenta,
            dismiss = {},
        ) {}
    }
}

data class IconPickerSection(val title: String)

fun ivyIcons(): List<Any> = listOf(
    IconPickerSection("Ivy"),
    "account",
    "category",
    "cash",
    "bank",
    "revolut",
    "clothes2",
    "clothes",
    "family",
    "star",
    "education",
    "fitness",
    "loan",
    "orderfood",
    "orderfood2",
    "pet",
    "restaurant",
    "selfdevelopment",
    "work",
    "vehicle",
    "atom",
    "bills",
    "birthday",
    "calculator",
    "camera",
    "chemistry",
    "coffee",
    "connect",
    "dna",
    "doctor",
    "document",
    "drink",
    "farmacy",
    "fingerprint",
    "fishfood",
    "food2",
    "fooddrink",
    "furniture",
    "gambling",
    "game",
    "gears",
    "gift",
    "groceries",
    "hairdresser",
    "health",
    "hike",
    "house",
    "insurance",
    "label",
    "leaf",
    "location",
    "makeup",
    "music",
    "notice",
    "people",
    "plant",
    "programming",
    "relationship",
    "rocket",
    "safe",
    "sail",
    "server",
    "shopping2",
    "shopping",
    "sports",
    "stats",
    "tools",
    "transport",
    "travel",
    "trees",
    "zeus",
    "calendar",
    "crown",
    "diamond",
    "palette",
    IconPickerSection("Brands"),
    "ic_vue_brands_triangle",
    "ic_vue_brands_trello",
    "ic_vue_brands_html5",
    "ic_vue_brands_spotify",
    "ic_vue_brands_bootsrap",
    "ic_vue_brands_dribbble",
    "ic_vue_brands_google_play",
    "ic_vue_brands_dropbox",
    "ic_vue_brands_js",
    "ic_vue_brands_drive",
    "ic_vue_brands_paypal",
    "ic_vue_brands_be",
    "ic_vue_brands_figma",
    "ic_vue_brands_messenger",
    "ic_vue_brands_facebook",
    "ic_vue_brands_framer",
    "ic_vue_brands_whatsapp",
    "ic_vue_brands_html3",
    "ic_vue_brands_zoom",
    "ic_vue_brands_ok",
    "ic_vue_brands_twitch",
    "ic_vue_brands_youtube",
    "ic_vue_brands_apple",
    "ic_vue_brands_android",
    "ic_vue_brands_slack",
    "ic_vue_brands_vuesax",
    "ic_vue_brands_blogger",
    "ic_vue_brands_photoshop",
    "ic_vue_brands_python",
    "ic_vue_brands_google",
    "ic_vue_brands_xd",
    "ic_vue_brands_illustrator",
    "ic_vue_brands_xiaomi",
    "ic_vue_brands_windows",
    "ic_vue_brands_snapchat",
    "ic_vue_brands_ui8",
    IconPickerSection("Building"),
    "ic_vue_building_building1",
    "ic_vue_building_buildings",
    "ic_vue_building_hospital",
    "ic_vue_building_building",
    "ic_vue_building_bank",
    "ic_vue_building_house",
    "ic_vue_building_courthouse",
    IconPickerSection("Chart"),
    "ic_vue_chart_diagram",
    "ic_vue_chart_graph",
    "ic_vue_chart_status_up",
    "ic_vue_chart_chart",
    "ic_vue_chart_trend_up",
    IconPickerSection("Crypto"),
    "ic_vue_crypto_dent",
    "ic_vue_crypto_icon",
    "ic_vue_crypto_decred",
    "ic_vue_crypto_ocean_protocol",
    "ic_vue_crypto_hedera_hashgraph",
    "ic_vue_crypto_binance_usd",
    "ic_vue_crypto_maker",
    "ic_vue_crypto_xrp",
    "ic_vue_crypto_harmony",
    "ic_vue_crypto_theta",
    "ic_vue_crypto_celsius_",
    "ic_vue_crypto_vibe",
    "ic_vue_crypto_augur",
    "ic_vue_crypto_graph",
    "ic_vue_crypto_monero",
    "ic_vue_crypto_aave",
    "ic_vue_crypto_dai",
    "ic_vue_crypto_litecoin",
    "ic_vue_crypto_tether",
    "ic_vue_crypto_thorchain",
    "ic_vue_crypto_nexo",
    "ic_vue_crypto_chainlink",
    "ic_vue_crypto_ethereum_classic",
    "ic_vue_crypto_usd_coin",
    "ic_vue_crypto_nem",
    "ic_vue_crypto_eos",
    "ic_vue_crypto_emercoin",
    "ic_vue_crypto_dash",
    "ic_vue_crypto_ontology",
    "ic_vue_crypto_ftx_token",
    "ic_vue_crypto_educare",
    "ic_vue_crypto_solana",
    "ic_vue_crypto_ethereum",
    "ic_vue_crypto_velas",
    "ic_vue_crypto_hex",
    "ic_vue_crypto_polkadot",
    "ic_vue_crypto_huobi_token",
    "ic_vue_crypto_polyswarm",
    "ic_vue_crypto_ankr",
    "ic_vue_crypto_enjin_coin",
    "ic_vue_crypto_polygon",
    "ic_vue_crypto_wing",
    "ic_vue_crypto_nebulas",
    "ic_vue_crypto_iost",
    "ic_vue_crypto_binance_coin",
    "ic_vue_crypto_kyber_network",
    "ic_vue_crypto_trontron",
    "ic_vue_crypto_stellar",
    "ic_vue_crypto_avalanche",
    "ic_vue_crypto_wanchain",
    "ic_vue_crypto_cardano",
    "ic_vue_crypto_okb",
    "ic_vue_crypto_stacks",
    "ic_vue_crypto_siacoin",
    "ic_vue_crypto_autonio",
    "ic_vue_crypto_civic",
    "ic_vue_crypto_zel",
    "ic_vue_crypto_quant",
    "ic_vue_crypto_tenx",
    "ic_vue_crypto_celo",
    "ic_vue_crypto_bitcoin",
    IconPickerSection("Delivery"),
    "ic_vue_delivery_package",
    "ic_vue_delivery_receive",
    "ic_vue_delivery_box1",
    "ic_vue_delivery_box",
    "ic_vue_delivery_truck",
    IconPickerSection("Design"),
    "ic_vue_design_bezier",
    "ic_vue_design_brush",
    "ic_vue_design_color_swatch",
    "ic_vue_design_scissors",
    "ic_vue_design_magicpen",
    "ic_vue_design_roller",
    "ic_vue_design_tool_pen",
    IconPickerSection("Dev"),
    "ic_vue_dev_code",
    "ic_vue_dev_hierarchy",
    "ic_vue_dev_relation",
    "ic_vue_dev_arrow",
    "ic_vue_dev_data",
    "ic_vue_dev_hashtag",
    IconPickerSection("Education"),
    "ic_vue_edu_planer",
    "ic_vue_edu_briefcase",
    "ic_vue_edu_award",
    "ic_vue_edu_glass",
    "ic_vue_edu_graduate_cap",
    "ic_vue_edu_calculator",
    "ic_vue_edu_note",
    "ic_vue_edu_magazine",
    "ic_vue_edu_pen",
    "ic_vue_edu_telescope",
    "ic_vue_edu_book",
    "ic_vue_edu_ruler_pen",
    "ic_vue_edu_todo",
    "ic_vue_edu_omega",
    "ic_vue_edu_bookmark",
    IconPickerSection("Files"),
    "ic_vue_files_folder_favorite",
    "ic_vue_files_folder",
    "ic_vue_files_folder_cloud",
    IconPickerSection("Location"),
    "ic_vue_location_map1",
    "ic_vue_location_map",
    "ic_vue_location_location",
    "ic_vue_location_global",
    "ic_vue_location_global_search",
    "ic_vue_location_routing",
    "ic_vue_location_discover",
    "ic_vue_location_radar",
    "ic_vue_location_global_edit",
    IconPickerSection("Main"),
    "ic_vue_main_cake",
    "ic_vue_main_reserve",
    "ic_vue_main_archive",
    "ic_vue_main_signpost",
    "ic_vue_main_coffee",
    "ic_vue_main_sport",
    "ic_vue_main_notification",
    "ic_vue_main_lamp_charge",
    "ic_vue_main_home",
    "ic_vue_main_judge",
    "ic_vue_main_timer",
    "ic_vue_main_lamp",
    "ic_vue_main_battery_charging",
    "ic_vue_main_calendar",
    "ic_vue_main_home_wifi",
    "ic_vue_main_tree",
    "ic_vue_main_battery_half",
    "ic_vue_main_send",
    "ic_vue_main_glass",
    "ic_vue_main_emoji_normal",
    "ic_vue_main_share",
    "ic_vue_main_trash",
    "ic_vue_main_milk",
    "ic_vue_main_lifebuoy",
    "ic_vue_main_broom",
    "ic_vue_main_gift",
    "ic_vue_main_clock",
    "ic_vue_main_emoji_happy",
    "ic_vue_main_home_safe",
    "ic_vue_main_crown",
    "ic_vue_main_cup",
    "ic_vue_main_emoji_sad",
    "ic_vue_main_pet",
    "ic_vue_main_flash",
    IconPickerSection("Media"),
    "ic_vue_media_microphone",
    "ic_vue_media_music",
    "ic_vue_media_voice",
    "ic_vue_media_image",
    "ic_vue_media_scissors",
    "ic_vue_media_mountains",
    "ic_vue_media_film",
    "ic_vue_media_photocamera",
    "ic_vue_media_film_play",
    "ic_vue_media_camera",
    "ic_vue_media_screenmirroring",
    "ic_vue_media_speaker",
    "ic_vue_media_play",
    "ic_vue_media_subtitle",
    "ic_vue_media_setting",
    IconPickerSection("Messages"),
    "ic_vue_messages_msg_favorite",
    "ic_vue_messages_direct",
    "ic_vue_messages_msg_notification",
    "ic_vue_messages_device_msg",
    "ic_vue_messages_edit",
    "ic_vue_messages_msgs",
    "ic_vue_messages_msg_text",
    "ic_vue_messages_letter",
    "ic_vue_messages_msg",
    "ic_vue_messages_msg_search",
    IconPickerSection("Money"),
    "ic_vue_money_bitcoin_refresh",
    "ic_vue_money_dollar",
    "ic_vue_money_archive",
    "ic_vue_money_coins",
    "ic_vue_money_discount",
    "ic_vue_money_recive",
    "ic_vue_money_card_send",
    "ic_vue_money_buy_crypto",
    "ic_vue_money_card_bitcoin",
    "ic_vue_money_buy_bitcoin",
    "ic_vue_money_ticket_star",
    "ic_vue_money_wallet",
    "ic_vue_money_send",
    "ic_vue_money_ticket_discount",
    "ic_vue_money_wallet_cards",
    "ic_vue_money_receipt_empty",
    "ic_vue_money_percentage",
    "ic_vue_money_math",
    "ic_vue_money_security_card",
    "ic_vue_money_wallet_money",
    "ic_vue_money_ticket",
    "ic_vue_money_card_receive",
    "ic_vue_money_wallet_empty",
    "ic_vue_money_transfer",
    "ic_vue_money_card_coin",
    "ic_vue_money_receipt_items",
    "ic_vue_money_tag",
    "ic_vue_money_receipt_discount",
    "ic_vue_money_card",
    IconPickerSection("PC"),
    "ic_vue_pc_charging",
    "ic_vue_pc_watch",
    "ic_vue_pc_headphone",
    "ic_vue_pc_gameboy",
    "ic_vue_pc_phone_call",
    "ic_vue_pc_setting",
    "ic_vue_pc_monitor",
    "ic_vue_pc_cpu",
    "ic_vue_pc_printer",
    "ic_vue_pc_bluetooth",
    "ic_vue_pc_wifi",
    "ic_vue_pc_game",
    "ic_vue_pc_speaker",
    "ic_vue_pc_phone",
    IconPickerSection("People"),
    "ic_vue_people_2persons",
    "ic_vue_people_person_tag",
    "ic_vue_people_person_search",
    "ic_vue_people_people",
    "ic_vue_people_person",
    IconPickerSection("Security"),
    "ic_vue_security_eye",
    "ic_vue_security_shield_security",
    "ic_vue_security_key",
    "ic_vue_security_alarm",
    "ic_vue_security_lock",
    "ic_vue_security_password",
    "ic_vue_security_radar",
    "ic_vue_security_shield_person",
    "ic_vue_security_shield",
    IconPickerSection("Shop"),
    "ic_vue_shop_cart",
    "ic_vue_shop_bag",
    "ic_vue_shop_barcode",
    "ic_vue_shop_bag1",
    "ic_vue_shop_shop",
    IconPickerSection("Support"),
    "ic_vue_support_star",
    "ic_vue_support_medal",
    "ic_vue_support_dislike",
    "ic_vue_support_like_dislike",
    "ic_vue_support_smileys",
    "ic_vue_support_heart",
    "ic_vue_support_like",
    IconPickerSection("Transport"),
    "ic_vue_transport_bus",
    "ic_vue_transport_airplane",
    "ic_vue_transport_train",
    "ic_vue_transport_ship",
    "ic_vue_transport_gas",
    "ic_vue_transport_car",
    "ic_vue_transport_car_wash",
    IconPickerSection("Type"),
    "ic_vue_type_link2",
    "ic_vue_type_text",
    "ic_vue_type_paperclip",
    "ic_vue_type_textalign_left",
    "ic_vue_type_translate",
    "ic_vue_type_textalign_right",
    "ic_vue_type_link",
    "ic_vue_type_textalign_center",
    "ic_vue_type_textalign_justifycenter",
    IconPickerSection("Weather"),
    "ic_vue_weather_wind",
    "ic_vue_weather_cloud",
    "ic_vue_weather_flash",
    "ic_vue_weather_moon",
    "ic_vue_weather_drop",
    "ic_vue_weather_cold",
    "ic_vue_weather_sun",
)
