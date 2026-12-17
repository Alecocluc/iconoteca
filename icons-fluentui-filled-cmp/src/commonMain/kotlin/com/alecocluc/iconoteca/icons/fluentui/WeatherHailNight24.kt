package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherHailNight24: ImageVector
    get() {
        if (_WeatherHailNight24 != null) {
            return _WeatherHailNight24!!
        }
        _WeatherHailNight24 = ImageVector.Builder(
            name = "WeatherHailNight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-3.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveTo(13f, 6f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineTo(7.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 6f)
                close()
                moveTo(6.6f, 2f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, 4.47f, 3.27f)
                curveToRelative(-1.98f, 0.56f, -3.4f, 2f, -4f, 3.95f)
                lineTo(7f, 9.46f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.2f, 0.04f)
                curveToRelative(-1.15f, 0.24f, -2.14f, 0.9f, -2.81f, 1.81f)
                lineToRelative(-0.16f, -0.08f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -1.64f, -1.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.37f, -1.13f)
                curveToRelative(1.64f, -0.59f, 2.53f, -1.25f, 3.03f, -2.21f)
                curveToRelative(0.55f, -1.06f, 0.66f, -2.18f, 0.29f, -3.68f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.59f, 2f)
                close()
            }
        }.build()
        return _WeatherHailNight24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHailNight24: ImageVector? = null
