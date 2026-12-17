package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PhotoFrame: ImageVector
    get() {
        if (_PhotoFrame != null) {
            return _PhotoFrame!!
        }
        _PhotoFrame = ImageVector.Builder(
            name = "PhotoFrame",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 840f)
                quadTo(177.25f, 840f, 168.63f, 831.37f)
                quadTo(160f, 822.75f, 160f, 810f)
                lineTo(160f, 760f)
                lineTo(100f, 760f)
                quadTo(76f, 760f, 58f, 742f)
                quadTo(40f, 724f, 40f, 700f)
                lineTo(40f, 220f)
                quadTo(40f, 196f, 58f, 178f)
                quadTo(76f, 160f, 100f, 160f)
                lineTo(860f, 160f)
                quadTo(884f, 160f, 902f, 178f)
                quadTo(920f, 196f, 920f, 220f)
                lineTo(920f, 700f)
                quadTo(920f, 724f, 902f, 742f)
                quadTo(884f, 760f, 860f, 760f)
                lineTo(800f, 760f)
                lineTo(800f, 810f)
                quadTo(800f, 822.75f, 791.38f, 831.37f)
                quadTo(782.75f, 840f, 770f, 840f)
                lineTo(190f, 840f)
                close()
                moveTo(100f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 700f)
                close()
                moveTo(220f, 590f)
                lineTo(740f, 590f)
                lineTo(580f, 376f)
                lineTo(440f, 556f)
                lineTo(340f, 436f)
                lineTo(220f, 590f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 220f)
                lineTo(100f, 700f)
                close()
            }
        }.build()
        return _PhotoFrame!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFrame: ImageVector? = null
