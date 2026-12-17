package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ScreenshotTablet: ImageVector
    get() {
        if (_ScreenshotTablet != null) {
            return _ScreenshotTablet!!
        }
        _ScreenshotTablet = ImageVector.Builder(
            name = "ScreenshotTablet",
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
                moveTo(550f, 680f)
                lineTo(710f, 680f)
                lineTo(710f, 520f)
                lineTo(670f, 520f)
                lineTo(670f, 640f)
                lineTo(550f, 640f)
                lineTo(550f, 680f)
                close()
                moveTo(250f, 440f)
                lineTo(290f, 440f)
                lineTo(290f, 320f)
                lineTo(410f, 320f)
                lineTo(410f, 280f)
                lineTo(250f, 280f)
                lineTo(250f, 440f)
                close()
            }
        }.build()
        return _ScreenshotTablet!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotTablet: ImageVector? = null
