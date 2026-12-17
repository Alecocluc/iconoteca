package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Hotel: ImageVector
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
                quadTo(834.81f, 260f, 877.41f, 302.59f)
                quadTo(920f, 345.19f, 920f, 405f)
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
                moveTo(513f, 569f)
                lineTo(860f, 569f)
                lineTo(860f, 405f)
                quadTo(860f, 369.94f, 835.03f, 344.97f)
                quadTo(810.06f, 320f, 775f, 320f)
                lineTo(513f, 320f)
                lineTo(513f, 569f)
                close()
                moveTo(302.5f, 437.5f)
                quadTo(316f, 424f, 316f, 405f)
                quadTo(316f, 386f, 302.5f, 372.5f)
                quadTo(289f, 359f, 270f, 359f)
                quadTo(251f, 359f, 237.5f, 372.5f)
                quadTo(224f, 386f, 224f, 405f)
                quadTo(224f, 424f, 237.5f, 437.5f)
                quadTo(251f, 451f, 270f, 451f)
                quadTo(289f, 451f, 302.5f, 437.5f)
                close()
                moveTo(270f, 405f)
                close()
                moveTo(513f, 320f)
                lineTo(513f, 569f)
                lineTo(513f, 320f)
                close()
            }
        }.build()
        return _Hotel!!
    }

@Suppress("ObjectPropertyName")
private var _Hotel: ImageVector? = null
