package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardDoubleArrowRight: ImageVector
    get() {
        if (_KeyboardDoubleArrowRight != null) {
            return _KeyboardDoubleArrowRight!!
        }
        _KeyboardDoubleArrowRight = ImageVector.Builder(
            name = "KeyboardDoubleArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(411f, 479f)
                lineTo(213f, 281f)
                lineTo(255f, 239f)
                lineTo(495f, 479f)
                lineTo(255f, 719f)
                lineTo(213f, 677f)
                lineTo(411f, 479f)
                close()
                moveTo(664f, 479f)
                lineTo(466f, 281f)
                lineTo(508f, 239f)
                lineTo(748f, 479f)
                lineTo(508f, 719f)
                lineTo(466f, 677f)
                lineTo(664f, 479f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowRight: ImageVector? = null
