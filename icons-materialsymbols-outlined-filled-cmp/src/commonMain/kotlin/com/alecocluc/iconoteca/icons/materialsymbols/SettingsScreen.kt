package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsScreen: ImageVector
    get() {
        if (_SettingsScreen != null) {
            return _SettingsScreen!!
        }
        _SettingsScreen = ImageVector.Builder(
            name = "SettingsScreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 880f)
                quadTo(556f, 880f, 538f, 862f)
                quadTo(520f, 844f, 520f, 820f)
                lineTo(520f, 620f)
                quadTo(520f, 596f, 538f, 578f)
                quadTo(556f, 560f, 580f, 560f)
                lineTo(860f, 560f)
                quadTo(884f, 560f, 902f, 578f)
                quadTo(920f, 596f, 920f, 620f)
                lineTo(920f, 820f)
                quadTo(920f, 844f, 902f, 862f)
                quadTo(884f, 880f, 860f, 880f)
                lineTo(580f, 880f)
                close()
                moveTo(388f, 880f)
                lineTo(368f, 754f)
                quadTo(349f, 747f, 328f, 735f)
                quadTo(307f, 723f, 291f, 710f)
                lineTo(173f, 764f)
                lineTo(80f, 600f)
                lineTo(188f, 521f)
                quadTo(186f, 512f, 185.5f, 500.5f)
                quadTo(185f, 489f, 185f, 480f)
                quadTo(185f, 471f, 185.5f, 459.5f)
                quadTo(186f, 448f, 188f, 439f)
                lineTo(80f, 360f)
                lineTo(173f, 196f)
                lineTo(291f, 250f)
                quadTo(307f, 237f, 328f, 225f)
                quadTo(349f, 213f, 368f, 207f)
                lineTo(388f, 80f)
                lineTo(572f, 80f)
                lineTo(592f, 206f)
                quadTo(611f, 213f, 632.5f, 224.5f)
                quadTo(654f, 236f, 669f, 250f)
                lineTo(787f, 196f)
                lineTo(880f, 360f)
                lineTo(772f, 437f)
                quadTo(773f, 447f, 773.5f, 458.5f)
                quadTo(774f, 470f, 774f, 479f)
                lineTo(609f, 479f)
                quadTo(609f, 425f, 571.5f, 387.5f)
                quadTo(534f, 350f, 480f, 350f)
                quadTo(426f, 350f, 388f, 388f)
                quadTo(350f, 426f, 350f, 480f)
                quadTo(350f, 522f, 374f, 555f)
                quadTo(398f, 588f, 436f, 602f)
                lineTo(436f, 880f)
                lineTo(388f, 880f)
                close()
            }
        }.build()
        return _SettingsScreen!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsScreen: ImageVector? = null
