package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSunnyLow20: ImageVector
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
                moveTo(5.55f, 10.02f)
                curveToRelative(0f, 0.33f, 0.04f, 0.66f, 0.11f, 0.98f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.36f, -5.47f)
                curveToRelative(-2.48f, 0f, -4.49f, 2.01f, -4.49f, 4.49f)
                close()
                moveToRelative(7.83f, 0.98f)
                horizontalLineTo(6.7f)
                arcToRelative(3.48f, 3.48f, 0f, true, true, 6.68f, 0f)
                close()
                moveToRelative(-3.35f, 7.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.01f)
                horizontalLineToRelative(-0.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 0.01f)
                close()
                moveTo(5f, 4.32f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(0.85f, 0.86f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.3f, 6f)
                lineToRelative(-0.07f, -0.05f)
                lineToRelative(-0.86f, -0.86f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 4.32f)
                close()
                moveToRelative(10.67f, 0.06f)
                curveToRelative(0.17f, 0.18f, 0.2f, 0.44f, 0.06f, 0.64f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-0.86f, 0.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.64f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(0.85f, -0.86f)
                curveToRelative(0.2f, -0.2f, 0.52f, -0.2f, 0.71f, 0f)
                close()
                moveToRelative(-5.65f, -2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.41f)
                verticalLineToRelative(1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, 0.1f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-1.2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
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
