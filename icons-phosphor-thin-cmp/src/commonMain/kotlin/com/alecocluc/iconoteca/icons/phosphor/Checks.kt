package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Checks: ImageVector
    get() {
        if (_Checks != null) {
            return _Checks!!
        }
        _Checks = ImageVector.Builder(
            name = "Checks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(146.8f, 82.85f)
                lineToRelative(-89.6f, 88f)
                arcToRelative(4f, 4f, 0f, false, true, -5.6f, 0f)
                lineTo(13.2f, 133.14f)
                arcToRelative(4f, 4f, 0f, false, true, 5.6f, -5.71f)
                lineToRelative(35.6f, 35f)
                lineToRelative(86.8f, -85.24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.6f, 5.7f)
                close()
                moveToRelative(96f, -5.65f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, 0f)
                lineToRelative(-86.8f, 85.24f)
                lineToRelative(-21.63f, -21.24f)
                arcToRelative(4f, 4f, 0f, true, false, -5.61f, 5.7f)
                lineToRelative(24.44f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 5.6f, 0f)
                lineToRelative(89.6f, -88f)
                arcTo(4f, 4f, 0f, false, false, 242.85f, 77.2f)
                close()
            }
        }.build()
        return _Checks!!
    }

@Suppress("ObjectPropertyName")
private var _Checks: ImageVector? = null
