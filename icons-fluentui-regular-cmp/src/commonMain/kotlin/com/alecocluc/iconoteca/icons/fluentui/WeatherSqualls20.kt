package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSqualls20: ImageVector
    get() {
        if (_WeatherSqualls20 != null) {
            return _WeatherSqualls20!!
        }
        _WeatherSqualls20 = ImageVector.Builder(
            name = "WeatherSqualls20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.57f, 6.11f)
                arcTo(3.25f, 3.25f, 0f, true, true, 9.75f, 10f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(7.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -2.2f, -2.7f)
                lineToRelative(-0.06f, 0.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, -0.2f)
                lineToRelative(0.06f, -0.29f)
                close()
                moveTo(13f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2.5f, 2.5f)
                horizontalLineToRelative(-1.38f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.1f, 1.61f)
                lineToRelative(-0.01f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.98f, -0.16f)
                verticalLineToRelative(0.03f)
                curveToRelative(0.1f, 0.6f, 0.64f, 1.05f, 1.25f, 1.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _WeatherSqualls20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls20: ImageVector? = null
