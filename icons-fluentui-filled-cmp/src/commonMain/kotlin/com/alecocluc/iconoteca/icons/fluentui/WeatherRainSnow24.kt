package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRainSnow24: ImageVector
    get() {
        if (_WeatherRainSnow24 != null) {
            return _WeatherRainSnow24!!
        }
        _WeatherRainSnow24 = ImageVector.Builder(
            name = "WeatherRainSnow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.53f, 17.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(12f, 4f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.63f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.37f)
                horizontalLineTo(16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.43f, 0f)
                horizontalLineTo(8.99f)
                lineTo(7.4f, 18.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, -0.65f)
                lineToRelative(0.05f, -0.1f)
                lineTo(7.26f, 16f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.37f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(-0.42f, 12.7f)
                curveToRelative(0.33f, 0.2f, 0.46f, 0.6f, 0.32f, 0.94f)
                lineToRelative(-0.05f, 0.09f)
                lineToRelative(-0.55f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, -0.66f)
                lineToRelative(0.05f, -0.1f)
                lineToRelative(0.55f, -0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, -0.27f)
                close()
                moveToRelative(5.45f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _WeatherRainSnow24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainSnow24: ImageVector? = null
