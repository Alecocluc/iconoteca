package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassThreeQuarter12: ImageVector
    get() {
        if (_HourglassThreeQuarter12 != null) {
            return _HourglassThreeQuarter12!!
        }
        _HourglassThreeQuarter12 = ImageVector.Builder(
            name = "HourglassThreeQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.05f)
                curveToRelative(0.01f, 0.73f, 0.38f, 1.24f, 0.65f, 1.54f)
                lineToRelative(0.37f, 0.36f)
                lineToRelative(0.29f, 0.26f)
                curveToRelative(0.18f, 0.18f, 0.37f, 0.4f, 0.52f, 0.79f)
                horizontalLineTo(4.16f)
                curveToRelative(0.15f, -0.39f, 0.35f, -0.61f, 0.53f, -0.79f)
                lineToRelative(0.28f, -0.26f)
                lineToRelative(0.37f, -0.36f)
                curveToRelative(0.27f, -0.3f, 0.64f, -0.8f, 0.66f, -1.54f)
                close()
                moveToRelative(1.02f, -2f)
                lineToRelative(-0.37f, 0.36f)
                curveToRelative(-0.27f, 0.3f, -0.64f, 0.8f, -0.65f, 1.54f)
                arcToRelative(2.32f, 2.32f, 0f, false, false, -0.66f, -1.54f)
                arcToRelative(5.81f, 5.81f, 0f, false, false, -0.37f, -0.36f)
                lineTo(4.91f, 4f)
                horizontalLineToRelative(2.17f)
                lineToRelative(-0.06f, 0.05f)
                close()
            }
        }.build()
        return _HourglassThreeQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassThreeQuarter12: ImageVector? = null
