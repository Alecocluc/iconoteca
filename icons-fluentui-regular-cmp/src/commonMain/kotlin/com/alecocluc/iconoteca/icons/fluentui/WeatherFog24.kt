package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherFog24: ImageVector
    get() {
        if (_WeatherFog24 != null) {
            return _WeatherFog24!!
        }
        _WeatherFog24 = ImageVector.Builder(
            name = "WeatherFog24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.74f, 19.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.6f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-2.99f, -2.98f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(12f, 3f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineTo(6.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 12f, 3f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, -3.88f, 3.9f)
                curveToRelative(0f, 0.35f, -0.32f, 0.63f, -0.68f, 0.63f)
                horizontalLineToRelative(-0.7f)
                curveToRelative(-1.25f, 0f, -2.27f, 1f, -2.27f, 2.24f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, 2.28f, 2.23f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.26f, 0f, 2.28f, -1f, 2.28f, -2.23f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, -2.28f, -2.24f)
                horizontalLineToRelative(-0.69f)
                curveToRelative(-0.36f, 0f, -0.68f, -0.28f, -0.68f, -0.64f)
                curveToRelative(0f, -2.28f, -1.8f, -3.89f, -3.88f, -3.89f)
                close()
            }
        }.build()
        return _WeatherFog24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherFog24: ImageVector? = null
