package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ScreenshotTablet: ImageVector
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
                moveTo(670f, 640f)
                lineTo(570f, 640f)
                quadTo(562f, 640f, 556f, 646f)
                quadTo(550f, 652f, 550f, 660f)
                quadTo(550f, 668f, 556f, 674f)
                quadTo(562f, 680f, 570f, 680f)
                lineTo(688f, 680f)
                quadTo(697f, 680f, 703.5f, 673f)
                quadTo(710f, 666f, 710f, 657f)
                lineTo(710f, 540f)
                quadTo(710f, 532f, 704f, 526f)
                quadTo(698f, 520f, 690f, 520f)
                quadTo(682f, 520f, 676f, 526f)
                quadTo(670f, 532f, 670f, 540f)
                lineTo(670f, 640f)
                close()
                moveTo(290f, 320f)
                lineTo(390f, 320f)
                quadTo(398f, 320f, 404f, 314f)
                quadTo(410f, 308f, 410f, 300f)
                quadTo(410f, 292f, 404f, 286f)
                quadTo(398f, 280f, 390f, 280f)
                lineTo(273f, 280f)
                quadTo(264f, 280f, 257f, 286.5f)
                quadTo(250f, 293f, 250f, 302f)
                lineTo(250f, 420f)
                quadTo(250f, 428f, 256f, 434f)
                quadTo(262f, 440f, 270f, 440f)
                quadTo(278f, 440f, 284f, 434f)
                quadTo(290f, 428f, 290f, 420f)
                lineTo(290f, 320f)
                close()
            }
        }.build()
        return _ScreenshotTablet!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotTablet: ImageVector? = null
