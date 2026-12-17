package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassThreeQuarter20: ImageVector
    get() {
        if (_HourglassThreeQuarter20 != null) {
            return _HourglassThreeQuarter20!!
        }
        _HourglassThreeQuarter20 = ImageVector.Builder(
            name = "HourglassThreeQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.16f, 5f)
                horizontalLineToRelative(7.68f)
                curveToRelative(-0.04f, 0.14f, -0.1f, 0.27f, -0.15f, 0.4f)
                curveToRelative(-0.21f, 0.45f, -0.52f, 0.85f, -0.91f, 1.16f)
                lineTo(11f, 8.09f)
                curveToRelative(-0.28f, 0.23f, -0.5f, 0.52f, -0.65f, 0.85f)
                curveToRelative(-0.18f, 0.33f, -0.28f, 0.69f, -0.29f, 1.06f)
                curveToRelative(0.01f, 0.37f, 0.11f, 0.73f, 0.29f, 1.06f)
                curveToRelative(0.15f, 0.33f, 0.37f, 0.62f, 0.65f, 0.85f)
                lineToRelative(1.78f, 1.53f)
                curveToRelative(0.39f, 0.31f, 0.7f, 0.71f, 0.91f, 1.16f)
                curveToRelative(0.2f, 0.44f, 0.3f, 0.92f, 0.31f, 1.4f)
                horizontalLineTo(6f)
                arcToRelative(3.41f, 3.41f, 0f, false, true, 1.22f, -2.56f)
                lineToRelative(1.82f, -1.52f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, 0.9f, -1.92f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, -0.9f, -1.92f)
                lineTo(7.22f, 6.56f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.16f, 5f)
                close()
            }
        }.build()
        return _HourglassThreeQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassThreeQuarter20: ImageVector? = null
