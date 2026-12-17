package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassOneQuarter20: ImageVector
    get() {
        if (_HourglassOneQuarter20 != null) {
            return _HourglassOneQuarter20!!
        }
        _HourglassOneQuarter20 = ImageVector.Builder(
            name = "HourglassOneQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.68f, 14f)
                arcTo(3.41f, 3.41f, 0f, false, false, 6f, 16f)
                horizontalLineToRelative(8f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -0.68f, -2f)
                horizontalLineTo(6.68f)
                close()
            }
        }.build()
        return _HourglassOneQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassOneQuarter20: ImageVector? = null
