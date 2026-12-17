package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowClockwise: ImageVector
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
                moveTo(238f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32.55f)
                lineToRelative(-30.38f, -27.8f)
                curveToRelative(-0.06f, -0.06f, -0.12f, -0.13f, -0.19f, -0.19f)
                arcToRelative(82f, 82f, 0f, true, false, -1.7f, 117.65f)
                arcToRelative(6f, 6f, 0f, false, true, 8.24f, 8.73f)
                arcTo(93.46f, 93.46f, 0f, false, true, 128f, 222f)
                horizontalLineToRelative(-1.28f)
                arcTo(94f, 94f, 0f, true, true, 194.37f, 61.4f)
                lineTo(226f, 90.35f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise: ImageVector? = null
