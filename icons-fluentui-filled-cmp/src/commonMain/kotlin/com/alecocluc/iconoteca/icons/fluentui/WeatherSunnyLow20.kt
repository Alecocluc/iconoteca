package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSunnyLow20: ImageVector
    get() {
        if (_WeatherSunnyLow20 != null) {
            return _WeatherSunnyLow20!!
        }
        _WeatherSunnyLow20 = ImageVector.Builder(
            name = "WeatherSunnyLow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.66f, 11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.38f, -5.47f)
                arcTo(4.48f, 4.48f, 0f, false, true, 14.4f, 11f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.16f)
                close()
                moveToRelative(4.47f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.21f, 0f)
                horizontalLineToRelative(0.21f)
                close()
                moveTo(5.08f, 4.38f)
                lineTo(5f, 4.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.77f)
                lineToRelative(0.86f, 0.86f)
                lineToRelative(0.07f, 0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, -0.76f)
                lineToRelative(-0.85f, -0.86f)
                close()
                moveToRelative(10.66f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.64f)
                lineToRelative(-0.85f, 0.86f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.64f)
                lineToRelative(0.86f, -0.86f)
                lineToRelative(0.06f, -0.07f)
                close()
                moveToRelative(-5.22f, -2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.1f)
                verticalLineToRelative(1.2f)
                lineToRelative(0.02f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, -0.1f)
                verticalLineToRelative(-1.2f)
                lineToRelative(-0.01f, -0.1f)
                close()
                moveTo(8.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(5f, 14f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14f)
                close()
            }
        }.build()
        return _WeatherSunnyLow20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSunnyLow20: ImageVector? = null
