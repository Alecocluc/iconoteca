package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BusinessChip: ImageVector
    get() {
        if (_BusinessChip != null) {
            return _BusinessChip!!
        }
        _BusinessChip = ImageVector.Builder(
            name = "BusinessChip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 640f)
                lineTo(640f, 640f)
                lineTo(640f, 400f)
                lineTo(560f, 400f)
                lineTo(560f, 320f)
                lineTo(400f, 320f)
                lineTo(400f, 400f)
                lineTo(320f, 400f)
                lineTo(320f, 640f)
                close()
                moveTo(435f, 400f)
                lineTo(435f, 355f)
                lineTo(525f, 355f)
                lineTo(525f, 400f)
                lineTo(435f, 400f)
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
        return _BusinessChip!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessChip: ImageVector? = null
