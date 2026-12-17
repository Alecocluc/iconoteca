package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretDoubleLeft: ImageVector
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
                moveTo(204.24f, 203.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-80f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(80f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(128.49f, 128f)
                close()
                moveTo(48.49f, 128f)
                lineToRelative(75.75f, -75.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-80f, 80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(80f, 80f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _CaretDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleLeft: ImageVector? = null
