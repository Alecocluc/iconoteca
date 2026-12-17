package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowClockwise: ImageVector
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
                moveTo(236f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(37.7f)
                lineTo(187.53f, 68.69f)
                lineToRelative(-0.13f, -0.12f)
                arcToRelative(84f, 84f, 0f, true, false, -1.75f, 120.51f)
                arcToRelative(4f, 4f, 0f, false, true, 5.5f, 5.82f)
                arcTo(91.43f, 91.43f, 0f, false, true, 128f, 220f)
                horizontalLineToRelative(-1.26f)
                arcTo(92f, 92f, 0f, true, true, 193f, 62.84f)
                lineToRelative(35f, 32.05f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise: ImageVector? = null
