package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHumidity32: ImageVector
    get() {
        if (_WeatherHumidity32 != null) {
            return _WeatherHumidity32!!
        }
        _WeatherHumidity32 = ImageVector.Builder(
            name = "WeatherHumidity32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(1.5f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(18f)
                close()
                moveTo(16f, 2f)
                curveToRelative(0.5f, 0f, 0.8f, 0.39f, 1.11f, 0.72f)
                curveToRelative(0.76f, 0.81f, 2.48f, 2.72f, 4.21f, 5.22f)
                arcTo(32.26f, 32.26f, 0f, false, true, 24.68f, 14f)
                horizontalLineTo(22.5f)
                arcToRelative(31.7f, 31.7f, 0f, false, false, -2.82f, -4.92f)
                arcTo(45.32f, 45.32f, 0f, false, false, 16f, 4.46f)
                arcToRelative(42f, 42f, 0f, false, false, -3.68f, 4.62f)
                arcTo(31.7f, 31.7f, 0f, false, false, 9.49f, 14f)
                horizontalLineTo(7.31f)
                curveToRelative(0.9f, -2.22f, 2.16f, -4.3f, 3.37f, -6.06f)
                arcToRelative(46.95f, 46.95f, 0f, false, true, 4.2f, -5.22f)
                curveTo(15.2f, 2.39f, 15.5f, 2f, 16f, 2f)
                close()
            }
        }.build()
        return _WeatherHumidity32!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity32: ImageVector? = null
