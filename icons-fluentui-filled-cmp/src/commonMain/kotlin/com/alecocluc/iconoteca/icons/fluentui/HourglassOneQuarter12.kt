package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassOneQuarter12: ImageVector
    get() {
        if (_HourglassOneQuarter12 != null) {
            return _HourglassOneQuarter12!!
        }
        _HourglassOneQuarter12 = ImageVector.Builder(
            name = "HourglassOneQuarter12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.3f, 8.21f)
                curveToRelative(0.19f, 0.18f, 0.38f, 0.4f, 0.53f, 0.79f)
                horizontalLineTo(4.16f)
                curveToRelative(0.15f, -0.39f, 0.35f, -0.61f, 0.53f, -0.79f)
                lineTo(4.9f, 8f)
                horizontalLineToRelative(2.17f)
                lineToRelative(0.23f, 0.21f)
                close()
            }
        }.build()
        return _HourglassOneQuarter12!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassOneQuarter12: ImageVector? = null
