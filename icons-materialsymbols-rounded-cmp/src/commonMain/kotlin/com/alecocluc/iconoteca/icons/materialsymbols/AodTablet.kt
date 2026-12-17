package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AodTablet: ImageVector
    get() {
        if (_AodTablet != null) {
            return _AodTablet!!
        }
        _AodTablet = ImageVector.Builder(
            name = "AodTablet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 450f)
                quadTo(332f, 450f, 326f, 444f)
                quadTo(320f, 438f, 320f, 430f)
                quadTo(320f, 422f, 326f, 416f)
                quadTo(332f, 410f, 340f, 410f)
                lineTo(620f, 410f)
                quadTo(628f, 410f, 634f, 416f)
                quadTo(640f, 422f, 640f, 430f)
                quadTo(640f, 438f, 634f, 444f)
                quadTo(628f, 450f, 620f, 450f)
                lineTo(340f, 450f)
                close()
                moveTo(380f, 570f)
                quadTo(372f, 570f, 366f, 564f)
                quadTo(360f, 558f, 360f, 550f)
                quadTo(360f, 542f, 366f, 536f)
                quadTo(372f, 530f, 380f, 530f)
                lineTo(580f, 530f)
                quadTo(588f, 530f, 594f, 536f)
                quadTo(600f, 542f, 600f, 550f)
                quadTo(600f, 558f, 594f, 564f)
                quadTo(588f, 570f, 580f, 570f)
                lineTo(380f, 570f)
                close()
                moveTo(100f, 800f)
                quadTo(75.25f, 800f, 57.63f, 782.37f)
                quadTo(40f, 764.75f, 40f, 740f)
                lineTo(40f, 220f)
                quadTo(40f, 195.25f, 57.63f, 177.62f)
                quadTo(75.25f, 160f, 100f, 160f)
                lineTo(860f, 160f)
                quadTo(884.75f, 160f, 902.38f, 177.62f)
                quadTo(920f, 195.25f, 920f, 220f)
                lineTo(920f, 740f)
                quadTo(920f, 764.75f, 902.38f, 782.37f)
                quadTo(884.75f, 800f, 860f, 800f)
                lineTo(100f, 800f)
                close()
                moveTo(130f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                lineTo(130f, 740f)
                lineTo(130f, 220f)
                close()
                moveTo(190f, 740f)
                lineTo(770f, 740f)
                lineTo(770f, 220f)
                lineTo(190f, 220f)
                lineTo(190f, 740f)
                close()
                moveTo(830f, 220f)
                lineTo(830f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                close()
                moveTo(830f, 220f)
                lineTo(860f, 220f)
                lineTo(830f, 220f)
                close()
                moveTo(130f, 220f)
                lineTo(100f, 220f)
                lineTo(130f, 220f)
                close()
            }
        }.build()
        return _AodTablet!!
    }

@Suppress("ObjectPropertyName")
private var _AodTablet: ImageVector? = null
