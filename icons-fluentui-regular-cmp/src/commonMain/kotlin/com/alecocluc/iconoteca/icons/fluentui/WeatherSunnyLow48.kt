package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSunnyLow48: ImageVector
    get() {
        if (_WeatherSunnyLow48 != null) {
            return _WeatherSunnyLow48!!
        }
        _WeatherSunnyLow48 = ImageVector.Builder(
            name = "WeatherSunnyLow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13.08f)
                arcTo(10.92f, 10.92f, 0f, false, true, 34.74f, 26f)
                horizontalLineToRelative(8.01f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(8.01f)
                arcTo(10.92f, 10.92f, 0f, false, true, 24f, 13.08f)
                close()
                moveTo(15.82f, 26f)
                horizontalLineToRelative(16.36f)
                arcTo(8.44f, 8.44f, 0f, false, false, 24f, 15.58f)
                arcTo(8.42f, 8.42f, 0f, false, false, 15.82f, 26f)
                close()
                moveTo(11.5f, 9.8f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(2.14f, 2.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.66f, 1.86f)
                lineToRelative(-0.1f, -0.09f)
                lineToRelative(-2.15f, -2.15f)
                arcTo(1.25f, 1.25f, 0f, false, true, 11.5f, 9.8f)
                close()
                moveToRelative(26.63f, 0.1f)
                curveToRelative(0.46f, 0.45f, 0.49f, 1.17f, 0.1f, 1.66f)
                lineToRelative(-0.1f, 0.1f)
                lineTo(36f, 13.81f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.86f, -1.67f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(2.15f, -2.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveTo(24f, 4f)
                curveToRelative(0.65f, 0f, 1.18f, 0.49f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(3.03f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0.13f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.7f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(-2.75f, 34f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(12f, 33.25f)
                curveToRelative(0f, -0.7f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-21.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _WeatherSunnyLow48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSunnyLow48: ImageVector? = null
