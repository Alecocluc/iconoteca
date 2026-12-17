package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowUp: ImageVector
    get() {
        if (_ArrowUp != null) {
            return _ArrowUp!!
        }
        _ArrowUp = ImageVector.Builder(
            name = "ArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.49f, 120.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(140f, 69f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(69f)
                lineTo(64.49f, 120.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(72f, 72f)
                arcTo(12f, 12f, 0f, false, true, 208.49f, 120.49f)
                close()
            }
        }.build()
        return _ArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp: ImageVector? = null
