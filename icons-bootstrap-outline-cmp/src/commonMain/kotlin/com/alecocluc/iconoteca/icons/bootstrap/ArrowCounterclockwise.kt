package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.ArrowCounterclockwise: ImageVector
    get() {
        if (_ArrowCounterclockwise != null) {
            return _ArrowCounterclockwise!!
        }
        _ArrowCounterclockwise = ImageVector.Builder(
            name = "ArrowCounterclockwise",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(5f, 5f, 0f, true, true, -4.546f, 2.914f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.908f, -0.417f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.466f)
                verticalLineTo(0.534f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.41f, -0.192f)
                lineTo(5.23f, 2.308f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, 0.384f)
                lineToRelative(2.36f, 1.966f)
                arcTo(0.25f, 0.25f, 0f, false, false, 8f, 4.466f)
            }
        }.build()
        return _ArrowCounterclockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise: ImageVector? = null
