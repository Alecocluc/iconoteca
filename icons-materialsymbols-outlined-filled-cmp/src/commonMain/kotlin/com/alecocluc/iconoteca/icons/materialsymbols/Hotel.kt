package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hotel: ImageVector
    get() {
        if (_Hotel != null) {
            return _Hotel!!
        }
        _Hotel = ImageVector.Builder(
            name = "Hotel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 760f)
                lineTo(40f, 175f)
                lineTo(100f, 175f)
                lineTo(100f, 569f)
                lineTo(453f, 569f)
                lineTo(453f, 260f)
                lineTo(775f, 260f)
                quadTo(835f, 260f, 877.5f, 302.5f)
                quadTo(920f, 345f, 920f, 405f)
                lineTo(920f, 760f)
                lineTo(860f, 760f)
                lineTo(860f, 629f)
                lineTo(100f, 629f)
                lineTo(100f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(194.5f, 480.5f)
                quadTo(164f, 450f, 164f, 405f)
                quadTo(164f, 360f, 194.5f, 329.5f)
                quadTo(225f, 299f, 270f, 299f)
                quadTo(315f, 299f, 345.5f, 329.5f)
                quadTo(376f, 360f, 376f, 405f)
                quadTo(376f, 450f, 345.5f, 480.5f)
                quadTo(315f, 511f, 270f, 511f)
                quadTo(225f, 511f, 194.5f, 480.5f)
                close()
            }
        }.build()
        return _Hotel!!
    }

@Suppress("ObjectPropertyName")
private var _Hotel: ImageVector? = null
