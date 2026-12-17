package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRainShowersNight24: ImageVector
    get() {
        if (_WeatherRainShowersNight24 != null) {
            return _WeatherRainShowersNight24!!
        }
        _WeatherRainShowersNight24 = ImageVector.Builder(
            name = "WeatherRainShowersNight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.01f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.63f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.37f)
                lineToRelative(-0.63f, -0.01f)
                lineToRelative(-1.55f, 2.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.34f, -0.66f)
                lineToRelative(0.04f, -0.09f)
                lineTo(15.94f, 18f)
                horizontalLineToRelative(-2.13f)
                lineToRelative(-1.54f, 2.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, -0.66f)
                lineToRelative(0.05f, -0.09f)
                lineToRelative(1.1f, -1.88f)
                horizontalLineTo(9.95f)
                lineTo(8.4f, 20.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, -0.66f)
                lineToRelative(0.05f, -0.09f)
                lineTo(8.2f, 18f)
                horizontalLineToRelative(-0.6f)
                arcTo(3.6f, 3.6f, 0f, false, true, 4f, 14.32f)
                arcToRelative(3.69f, 3.69f, 0f, false, true, 3.7f, -3.68f)
                horizontalLineToRelative(0.07f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 6.01f)
                close()
                moveToRelative(-6.41f, -4f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, 4.47f, 3.26f)
                curveToRelative(-1.98f, 0.56f, -3.4f, 2f, -4f, 3.95f)
                lineTo(7f, 9.46f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.2f, 0.04f)
                curveToRelative(-1.15f, 0.24f, -2.14f, 0.9f, -2.81f, 1.81f)
                lineToRelative(-0.16f, -0.08f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -1.64f, -1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.37f, -1.14f)
                curveToRelative(1.64f, -0.59f, 2.52f, -1.25f, 3.03f, -2.21f)
                curveToRelative(0.55f, -1.06f, 0.66f, -2.18f, 0.29f, -3.68f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.59f, 2f)
                close()
            }
        }.build()
        return _WeatherRainShowersNight24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainShowersNight24: ImageVector? = null
