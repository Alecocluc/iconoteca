package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MobileHandLeft: ImageVector
    get() {
        if (_MobileHandLeft != null) {
            return _MobileHandLeft!!
        }
        _MobileHandLeft = ImageVector.Builder(
            name = "MobileHandLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 880f)
                lineTo(641f, 638f)
                lineTo(547f, 540f)
                lineTo(382f, 606f)
                lineTo(382f, 260f)
                lineTo(282f, 260f)
                lineTo(282f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(438f, 880f)
                close()
                moveTo(280f, 880f)
                quadTo(230f, 880f, 195f, 845f)
                quadTo(160f, 810f, 160f, 760f)
                lineTo(160f, 442f)
                lineTo(282f, 320f)
                lineTo(322f, 320f)
                lineTo(322f, 696f)
                lineTo(532f, 610f)
                lineTo(561f, 640f)
                lineTo(381f, 855f)
                quadTo(370f, 868f, 355f, 874f)
                quadTo(340f, 880f, 323f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(562.5f, 271.5f)
                quadTo(571f, 263f, 571f, 250f)
                quadTo(571f, 237f, 562.5f, 228.5f)
                quadTo(554f, 220f, 541f, 220f)
                quadTo(528f, 220f, 519.5f, 228.5f)
                quadTo(511f, 237f, 511f, 250f)
                quadTo(511f, 263f, 519.5f, 271.5f)
                quadTo(528f, 280f, 541f, 280f)
                quadTo(554f, 280f, 562.5f, 271.5f)
                close()
            }
        }.build()
        return _MobileHandLeft!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHandLeft: ImageVector? = null
