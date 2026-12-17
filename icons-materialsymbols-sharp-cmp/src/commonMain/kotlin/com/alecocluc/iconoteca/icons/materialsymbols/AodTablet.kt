package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AodTablet: ImageVector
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
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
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
                moveTo(320f, 450f)
                lineTo(320f, 410f)
                lineTo(640f, 410f)
                lineTo(640f, 450f)
                lineTo(320f, 450f)
                close()
                moveTo(360f, 570f)
                lineTo(360f, 530f)
                lineTo(600f, 530f)
                lineTo(600f, 570f)
                lineTo(360f, 570f)
                close()
            }
        }.build()
        return _AodTablet!!
    }

@Suppress("ObjectPropertyName")
private var _AodTablet: ImageVector? = null
