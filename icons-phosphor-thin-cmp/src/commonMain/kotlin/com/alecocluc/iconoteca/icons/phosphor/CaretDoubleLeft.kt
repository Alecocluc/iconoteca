package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretDoubleLeft: ImageVector
    get() {
        if (_CaretDoubleLeft != null) {
            return _CaretDoubleLeft!!
        }
        _CaretDoubleLeft = ImageVector.Builder(
            name = "CaretDoubleLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.83f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-80f, -80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(80f, -80f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(125.66f, 128f)
                close()
                moveTo(45.66f, 128f)
                lineToRelative(77.17f, -77.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineToRelative(-80f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(80f, 80f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _CaretDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleLeft: ImageVector? = null
