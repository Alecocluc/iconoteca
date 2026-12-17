package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExtensionOff: ImageVector
    get() {
        if (_ExtensionOff != null) {
            return _ExtensionOff!!
        }
        _ExtensionOff = ImageVector.Builder(
            name = "ExtensionOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 714f)
                lineTo(246f, 160f)
                lineTo(328f, 160f)
                quadTo(335f, 111f, 372f, 78f)
                quadTo(409f, 45f, 459f, 45f)
                quadTo(508f, 45f, 545f, 78f)
                quadTo(582f, 111f, 590f, 160f)
                lineTo(729f, 160f)
                quadTo(759f, 160f, 779.5f, 180.5f)
                quadTo(800f, 201f, 800f, 231f)
                lineTo(800f, 378f)
                quadTo(838f, 396f, 860.5f, 427.5f)
                quadTo(883f, 459f, 883f, 502f)
                quadTo(883f, 545f, 860.5f, 577f)
                quadTo(838f, 609f, 800f, 626f)
                lineTo(800f, 714f)
                close()
                moveTo(841f, 927f)
                lineTo(33f, 119f)
                lineTo(76f, 76f)
                lineTo(884f, 884f)
                lineTo(841f, 927f)
                close()
                moveTo(191f, 840f)
                quadTo(162f, 840f, 141f, 819f)
                quadTo(120f, 798f, 120f, 768f)
                lineTo(120f, 629f)
                quadTo(172f, 626f, 208f, 590f)
                quadTo(244f, 554f, 244f, 502f)
                quadTo(244f, 450f, 208f, 413.5f)
                quadTo(172f, 377f, 121f, 375f)
                lineTo(121f, 160f)
                lineTo(800f, 840f)
                lineTo(191f, 840f)
                close()
            }
        }.build()
        return _ExtensionOff!!
    }

@Suppress("ObjectPropertyName")
private var _ExtensionOff: ImageVector? = null
