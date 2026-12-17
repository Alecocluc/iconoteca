package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowCounterClockwise: ImageVector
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
                moveTo(228f, 128f)
                arcToRelative(100f, 100f, 0f, false, true, -98.66f, 100f)
                horizontalLineTo(128f)
                arcToRelative(99.39f, 99.39f, 0f, false, true, -68.62f, -27.29f)
                arcToRelative(12f, 12f, 0f, false, true, 16.48f, -17.45f)
                arcToRelative(76f, 76f, 0f, true, false, -1.57f, -109f)
                curveToRelative(-0.13f, 0.13f, -0.25f, 0.25f, -0.39f, 0.37f)
                lineTo(54.89f, 92f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(76.72f)
                lineTo(57.48f, 57.06f)
                arcTo(100f, 100f, 0f, false, true, 228f, 128f)
                close()
            }
        }.build()
        return _ArrowCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterClockwise: ImageVector? = null
