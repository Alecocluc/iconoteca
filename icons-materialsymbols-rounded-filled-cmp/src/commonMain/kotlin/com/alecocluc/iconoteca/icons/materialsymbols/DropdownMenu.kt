package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DropdownMenu: ImageVector
    get() {
        if (_DropdownMenu != null) {
            return _DropdownMenu!!
        }
        _DropdownMenu = ImageVector.Builder(
            name = "DropdownMenu",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(601f, 559f)
                lineTo(694f, 466f)
                quadTo(701f, 459f, 697.5f, 449.5f)
                quadTo(694f, 440f, 684f, 440f)
                lineTo(476f, 440f)
                quadTo(466f, 440f, 462.5f, 449.5f)
                quadTo(459f, 459f, 466f, 466f)
                lineTo(559f, 559f)
                quadTo(568f, 568f, 580f, 568f)
                quadTo(592f, 568f, 601f, 559f)
                close()
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                lineTo(640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                lineTo(320f, 760f)
                close()
            }
        }.build()
        return _DropdownMenu!!
    }

@Suppress("ObjectPropertyName")
private var _DropdownMenu: ImageVector? = null
