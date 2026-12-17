package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassOneQuarter24: ImageVector
    get() {
        if (_HourglassOneQuarter24 != null) {
            return _HourglassOneQuarter24!!
        }
        _HourglassOneQuarter24 = ImageVector.Builder(
            name = "HourglassOneQuarter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.92f, 16f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -1.42f, 2.65f)
                verticalLineToRelative(0.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, 0.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, -0.25f)
                verticalLineToRelative(-0.6f)
                arcTo(3.24f, 3.24f, 0f, false, false, 16.08f, 16f)
                horizontalLineTo(7.92f)
                close()
            }
        }.build()
        return _HourglassOneQuarter24!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassOneQuarter24: ImageVector? = null
