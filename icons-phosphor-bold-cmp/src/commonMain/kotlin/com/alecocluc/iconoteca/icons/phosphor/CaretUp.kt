package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretUp: ImageVector
    get() {
        if (_CaretUp != null) {
            return _CaretUp!!
        }
        _CaretUp = ImageVector.Builder(
            name = "CaretUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 168.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(128f, 97f)
                lineTo(56.49f, 168.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(80f, 80f)
                arcTo(12f, 12f, 0f, false, true, 216.49f, 168.49f)
                close()
            }
        }.build()
        return _CaretUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp: ImageVector? = null
