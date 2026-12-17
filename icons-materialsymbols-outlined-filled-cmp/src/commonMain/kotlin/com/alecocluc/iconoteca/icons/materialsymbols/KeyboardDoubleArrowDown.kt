package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardDoubleArrowDown: ImageVector
    get() {
        if (_KeyboardDoubleArrowDown != null) {
            return _KeyboardDoubleArrowDown!!
        }
        _KeyboardDoubleArrowDown = ImageVector.Builder(
            name = "KeyboardDoubleArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 760f)
                lineTo(240f, 520f)
                lineTo(282f, 478f)
                lineTo(480f, 676f)
                lineTo(678f, 478f)
                lineTo(720f, 520f)
                lineTo(480f, 760f)
                close()
                moveTo(480f, 507f)
                lineTo(240f, 267f)
                lineTo(282f, 225f)
                lineTo(480f, 423f)
                lineTo(678f, 225f)
                lineTo(720f, 267f)
                lineTo(480f, 507f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowDown: ImageVector? = null
