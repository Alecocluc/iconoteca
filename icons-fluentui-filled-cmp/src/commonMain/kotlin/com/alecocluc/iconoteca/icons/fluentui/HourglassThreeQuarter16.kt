package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HourglassThreeQuarter16: ImageVector
    get() {
        if (_HourglassThreeQuarter16 != null) {
            return _HourglassThreeQuarter16!!
        }
        _HourglassThreeQuarter16 = ImageVector.Builder(
            name = "HourglassThreeQuarter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.28f, 4f)
                lineToRelative(0.06f, 0.11f)
                curveToRelative(0.16f, 0.31f, 0.38f, 0.55f, 0.68f, 0.8f)
                lineToRelative(0.32f, 0.28f)
                lineToRelative(0.19f, 0.15f)
                curveToRelative(0.18f, 0.15f, 0.4f, 0.33f, 0.6f, 0.56f)
                arcTo(3f, 3f, 0f, false, true, 8f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, 0.86f, -2.1f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, 0.8f, -0.71f)
                lineToRelative(0.32f, -0.27f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, 0.74f, -0.92f)
                horizontalLineTo(5.28f)
                close()
                moveToRelative(-0.25f, 9f)
                horizontalLineToRelative(5.94f)
                arcToRelative(2.98f, 2.98f, 0f, false, false, -0.3f, -1.11f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -0.69f, -0.81f)
                lineToRelative(-0.32f, -0.27f)
                lineToRelative(-0.19f, -0.15f)
                curveToRelative(-0.18f, -0.15f, -0.4f, -0.34f, -0.61f, -0.56f)
                arcTo(3f, 3f, 0f, false, true, 8f, 8f)
                arcToRelative(3f, 3f, 0f, false, true, -0.86f, 2.1f)
                curveToRelative(-0.2f, 0.22f, -0.43f, 0.41f, -0.61f, 0.56f)
                lineToRelative(-0.19f, 0.15f)
                lineToRelative(-0.32f, 0.27f)
                curveToRelative(-0.3f, 0.26f, -0.52f, 0.5f, -0.68f, 0.8f)
                curveToRelative(-0.14f, 0.25f, -0.26f, 0.6f, -0.31f, 1.12f)
                close()
            }
        }.build()
        return _HourglassThreeQuarter16!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassThreeQuarter16: ImageVector? = null
