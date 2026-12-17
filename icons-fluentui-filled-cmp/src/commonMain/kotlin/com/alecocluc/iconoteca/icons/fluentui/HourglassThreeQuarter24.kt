package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassThreeQuarter24: ImageVector
    get() {
        if (_HourglassThreeQuarter24 != null) {
            return _HourglassThreeQuarter24!!
        }
        _HourglassThreeQuarter24 = ImageVector.Builder(
            name = "HourglassThreeQuarter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.97f, 7f)
                curveToRelative(0.24f, 0.4f, 0.56f, 0.74f, 0.95f, 1f)
                lineTo(10f, 9.48f)
                curveToRelative(0.42f, 0.28f, 0.77f, 0.65f, 1.02f, 1.09f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, 0f, 2.86f)
                curveToRelative(-0.25f, 0.44f, -0.6f, 0.81f, -1.02f, 1.09f)
                lineTo(7.92f, 16f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -1.42f, 2.65f)
                verticalLineToRelative(0.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, 0.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, -0.25f)
                verticalLineToRelative(-0.6f)
                arcTo(3.24f, 3.24f, 0f, false, false, 16.08f, 16f)
                lineTo(14f, 14.52f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, -1.02f, -1.09f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, 0f, -2.86f)
                curveToRelative(0.25f, -0.44f, 0.6f, -0.81f, 1.02f, -1.09f)
                lineTo(16.08f, 8f)
                curveToRelative(0.39f, -0.26f, 0.7f, -0.6f, 0.95f, -1f)
                horizontalLineTo(6.97f)
                close()
            }
        }.build()
        return _HourglassThreeQuarter24!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassThreeQuarter24: ImageVector? = null
