package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassOneQuarter16: ImageVector
    get() {
        if (_HourglassOneQuarter16 != null) {
            return _HourglassOneQuarter16!!
        }
        _HourglassOneQuarter16 = ImageVector.Builder(
            name = "HourglassOneQuarter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.11f, 11f)
                lineToRelative(-0.1f, 0.08f)
                curveToRelative(-0.29f, 0.26f, -0.51f, 0.5f, -0.67f, 0.8f)
                curveToRelative(-0.14f, 0.25f, -0.26f, 0.6f, -0.31f, 1.12f)
                horizontalLineToRelative(5.94f)
                arcToRelative(2.98f, 2.98f, 0f, false, false, -0.3f, -1.11f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -0.78f, -0.89f)
                horizontalLineTo(6.1f)
                close()
            }
        }.build()
        return _HourglassOneQuarter16!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassOneQuarter16: ImageVector? = null
