package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BracketsAngle: ImageVector
    get() {
        if (_BracketsAngle != null) {
            return _BracketsAngle!!
        }
        _BracketsAngle = ImageVector.Builder(
            name = "BracketsAngle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90.12f, 46.44f)
                lineTo(38.22f, 128f)
                lineToRelative(51.9f, 81.56f)
                arcToRelative(12f, 12f, 0f, true, true, -20.24f, 12.88f)
                lineToRelative(-56f, -88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -12.88f)
                lineToRelative(56f, -88f)
                arcTo(12f, 12f, 0f, false, true, 90.12f, 46.44f)
                close()
                moveToRelative(152f, 75.12f)
                lineToRelative(-56f, -88f)
                arcToRelative(12f, 12f, 0f, true, false, -20.24f, 12.88f)
                lineTo(217.78f, 128f)
                lineToRelative(-51.9f, 81.56f)
                arcToRelative(12f, 12f, 0f, true, false, 20.24f, 12.88f)
                lineToRelative(56f, -88f)
                arcTo(12f, 12f, 0f, false, false, 242.12f, 121.56f)
                close()
            }
        }.build()
        return _BracketsAngle!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsAngle: ImageVector? = null
