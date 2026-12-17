package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowCounterClockwise: ImageVector
    get() {
        if (_ArrowCounterClockwise != null) {
            return _ArrowCounterClockwise!!
        }
        _ArrowCounterClockwise = ImageVector.Builder(
            name = "ArrowCounterClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 128f)
                arcToRelative(92f, 92f, 0f, false, true, -90.77f, 92f)
                horizontalLineTo(128f)
                arcToRelative(91.47f, 91.47f, 0f, false, true, -63.13f, -25.1f)
                arcToRelative(4f, 4f, 0f, true, true, 5.5f, -5.82f)
                arcTo(84f, 84f, 0f, true, false, 68.6f, 68.57f)
                lineToRelative(-0.13f, 0.12f)
                lineTo(34.3f, 100f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(94.89f)
                lineToRelative(35f, -32f)
                arcTo(92f, 92f, 0f, false, true, 220f, 128f)
                close()
            }
        }.build()
        return _ArrowCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterClockwise: ImageVector? = null
