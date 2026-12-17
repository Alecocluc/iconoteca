package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardArrowLeft: ImageVector
    get() {
        if (_KeyboardArrowLeft != null) {
            return _KeyboardArrowLeft!!
        }
        _KeyboardArrowLeft = ImageVector.Builder(
            name = "KeyboardArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(561f, 720f)
                lineTo(320f, 479f)
                lineTo(561f, 238f)
                lineTo(604f, 281f)
                lineTo(406f, 479f)
                lineTo(604f, 677f)
                lineTo(561f, 720f)
                close()
            }
        }.build()
        return _KeyboardArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowLeft: ImageVector? = null
