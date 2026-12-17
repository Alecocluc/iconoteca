package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassHalf24: ImageVector
    get() {
        if (_HourglassHalf24 != null) {
            return _HourglassHalf24!!
        }
        _HourglassHalf24 = ImageVector.Builder(
            name = "HourglassHalf24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 19.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, -0.25f)
                verticalLineToRelative(-0.6f)
                arcTo(3.24f, 3.24f, 0f, false, false, 16.08f, 16f)
                lineTo(14f, 14.52f)
                arcTo(3.22f, 3.22f, 0f, false, true, 12.56f, 12f)
                horizontalLineToRelative(-1.12f)
                arcTo(3.22f, 3.22f, 0f, false, true, 10f, 14.52f)
                lineTo(7.92f, 16f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -1.42f, 2.65f)
                verticalLineToRelative(0.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.25f, 0.25f)
                close()
            }
        }.build()
        return _HourglassHalf24!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHalf24: ImageVector? = null
