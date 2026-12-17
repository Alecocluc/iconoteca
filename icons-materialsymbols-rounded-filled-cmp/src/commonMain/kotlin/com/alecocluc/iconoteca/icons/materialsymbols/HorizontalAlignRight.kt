package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HorizontalAlignRight: ImageVector
    get() {
        if (_HorizontalAlignRight != null) {
            return _HorizontalAlignRight!!
        }
        _HorizontalAlignRight = ImageVector.Builder(
            name = "HorizontalAlignRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(788.5f, 791.5f)
                quadTo(780f, 783f, 780f, 770f)
                lineTo(780f, 190f)
                quadTo(780f, 177f, 788.5f, 168.5f)
                quadTo(797f, 160f, 810f, 160f)
                quadTo(823f, 160f, 831.5f, 168.5f)
                quadTo(840f, 177f, 840f, 190f)
                lineTo(840f, 770f)
                quadTo(840f, 783f, 831.5f, 791.5f)
                quadTo(823f, 800f, 810f, 800f)
                quadTo(797f, 800f, 788.5f, 791.5f)
                close()
                moveTo(604f, 510f)
                lineTo(150f, 510f)
                quadTo(137f, 510f, 128.5f, 501.5f)
                quadTo(120f, 493f, 120f, 480f)
                quadTo(120f, 467f, 128.5f, 458.5f)
                quadTo(137f, 450f, 150f, 450f)
                lineTo(604f, 450f)
                lineTo(508f, 354f)
                quadTo(499f, 345f, 499.5f, 333f)
                quadTo(500f, 321f, 509f, 312f)
                quadTo(518f, 303f, 530.5f, 303f)
                quadTo(543f, 303f, 552f, 312f)
                lineTo(699f, 459f)
                quadTo(704f, 464f, 706f, 469f)
                quadTo(708f, 474f, 708f, 480f)
                quadTo(708f, 486f, 706f, 491f)
                quadTo(704f, 496f, 699f, 501f)
                lineTo(547f, 653f)
                quadTo(538f, 662f, 525.5f, 661.5f)
                quadTo(513f, 661f, 504f, 652f)
                quadTo(495f, 643f, 495f, 630.5f)
                quadTo(495f, 618f, 504f, 609f)
                lineTo(604f, 510f)
                close()
            }
        }.build()
        return _HorizontalAlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalAlignRight: ImageVector? = null
