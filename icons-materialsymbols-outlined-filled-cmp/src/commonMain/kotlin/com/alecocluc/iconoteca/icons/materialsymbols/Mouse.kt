package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(363f, 880f, 281.5f, 798.5f)
                quadTo(200f, 717f, 200f, 600f)
                lineTo(200f, 400f)
                lineTo(760f, 400f)
                lineTo(760f, 600f)
                quadTo(760f, 717f, 678.5f, 798.5f)
                quadTo(597f, 880f, 480f, 880f)
                close()
                moveTo(200f, 340f)
                quadTo(200f, 232f, 271.5f, 152.5f)
                quadTo(343f, 73f, 450f, 62f)
                lineTo(450f, 340f)
                lineTo(200f, 340f)
                close()
                moveTo(510f, 340f)
                lineTo(510f, 62f)
                quadTo(617f, 73f, 688.5f, 152.5f)
                quadTo(760f, 232f, 760f, 340f)
                lineTo(510f, 340f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
