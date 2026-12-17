package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassHalf20: ImageVector
    get() {
        if (_HourglassHalf20 != null) {
            return _HourglassHalf20!!
        }
        _HourglassHalf20 = ImageVector.Builder(
            name = "HourglassHalf20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.94f, 10f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -0.9f, 1.92f)
                lineToRelative(-1.82f, 1.52f)
                arcTo(3.41f, 3.41f, 0f, false, false, 6f, 16f)
                horizontalLineToRelative(8f)
                curveToRelative(0f, -0.48f, -0.11f, -0.96f, -0.31f, -1.4f)
                arcToRelative(3.37f, 3.37f, 0f, false, false, -0.91f, -1.16f)
                lineTo(11f, 11.91f)
                curveToRelative(-0.28f, -0.23f, -0.5f, -0.52f, -0.65f, -0.85f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -0.29f, -1.06f)
                horizontalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _HourglassHalf20!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHalf20: ImageVector? = null
