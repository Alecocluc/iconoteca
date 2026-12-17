package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSqualls48: ImageVector
    get() {
        if (_WeatherSqualls48 != null) {
            return _WeatherSqualls48!!
        }
        _WeatherSqualls48 = ImageVector.Builder(
            name = "WeatherSqualls48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 15.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 8.5f, 8.5f)
                horizontalLineToRelative(-17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(17f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -5.5f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(17.1f, 8.42f)
                arcTo(6.5f, 6.5f, 0f, false, true, 37.4f, 19f)
                horizontalLineToRelative(0.1f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                horizontalLineToRelative(-2.3f)
                arcToRelative(6f, 6f, 0f, true, true, -10.74f, 5.3f)
                lineToRelative(-0.1f, -0.22f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.77f, -1.16f)
                lineToRelative(0.1f, 0.23f)
                arcTo(3f, 3f, 0f, true, false, 30f, 32f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(32f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineToRelative(-0.1f)
                curveToRelative(-1.6f, 0f, -3f, 1.1f, -3.4f, 2.65f)
                lineToRelative(-0.04f, 0.21f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.92f, -0.72f)
                lineToRelative(0.06f, -0.22f)
                close()
            }
        }.build()
        return _WeatherSqualls48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls48: ImageVector? = null
