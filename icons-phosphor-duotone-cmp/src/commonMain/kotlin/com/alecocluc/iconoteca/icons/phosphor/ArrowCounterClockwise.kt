package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowCounterClockwise: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 104f)
                horizontalLineTo(24f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195.88f, 60.08f)
                arcTo(96.08f, 96.08f, 0f, false, false, 60.25f, 60f)
                lineTo(49.31f, 70f)
                lineTo(29.66f, 50.3f)
                arcTo(8f, 8f, 0f, false, false, 16f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-17f, -17f)
                lineToRelative(10.54f, -9.65f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, 0.26f, -0.25f)
                arcToRelative(80f, 80f, 0f, true, true, 1.65f, 114.78f)
                arcToRelative(8f, 8f, 0f, false, false, -11f, 11.63f)
                arcTo(95.38f, 95.38f, 0f, false, false, 128f, 224f)
                horizontalLineToRelative(1.32f)
                arcTo(96f, 96f, 0f, false, false, 195.88f, 60.08f)
                close()
                moveTo(32f, 96f)
                verticalLineTo(75.28f)
                lineTo(52.69f, 96f)
                close()
            }
        }.build()
        return _ArrowCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterClockwise: ImageVector? = null
