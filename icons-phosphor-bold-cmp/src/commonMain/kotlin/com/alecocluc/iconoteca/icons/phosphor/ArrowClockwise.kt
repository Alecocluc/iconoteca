package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowClockwise: ImageVector
    get() {
        if (_ArrowClockwise != null) {
            return _ArrowClockwise!!
        }
        _ArrowClockwise = ImageVector.Builder(
            name = "ArrowClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(201.1f)
                lineToRelative(-19f, -17.38f)
                curveToRelative(-0.13f, -0.12f, -0.26f, -0.24f, -0.38f, -0.37f)
                arcTo(76f, 76f, 0f, true, false, 127f, 204f)
                horizontalLineToRelative(1f)
                arcToRelative(75.53f, 75.53f, 0f, false, false, 52.15f, -20.72f)
                arcToRelative(12f, 12f, 0f, false, true, 16.49f, 17.45f)
                arcTo(99.45f, 99.45f, 0f, false, true, 128f, 228f)
                horizontalLineToRelative(-1.37f)
                arcTo(100f, 100f, 0f, true, true, 198.51f, 57.06f)
                lineTo(220f, 76.72f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise: ImageVector? = null
