package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherThunderstorm20: ImageVector
    get() {
        if (_WeatherThunderstorm20 != null) {
            return _WeatherThunderstorm20!!
        }
        _WeatherThunderstorm20 = ImageVector.Builder(
            name = "WeatherThunderstorm20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.61f, 12.13f)
                curveToRelative(0.2f, 0.18f, 0.22f, 0.5f, 0.04f, 0.7f)
                lineTo(10.62f, 14f)
                horizontalLineToRelative(1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.81f)
                lineToRelative(-2.46f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, -0.62f)
                lineToRelative(1.8f, -2.19f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.37f, -0.83f)
                lineToRelative(1.78f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.04f)
                close()
                moveTo(11f, 6f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 18f, 12.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 15.13f, 15f)
                horizontalLineToRelative(-1.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.15f, -1.97f)
                lineToRelative(-0.13f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.56f, -1.4f)
                lineToRelative(-1.7f, 1.89f)
                curveToRelative(-0.4f, 0.45f, -0.47f, 1.02f, -0.3f, 1.5f)
                horizontalLineToRelative(-1.2f)
                arcTo(2.82f, 2.82f, 0f, false, true, 4f, 12.24f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 2.87f, -2.77f)
                horizontalLineToRelative(0.06f)
                curveTo(7.13f, 7.57f, 8.53f, 6f, 11f, 6f)
                close()
                moveTo(8.4f, 3f)
                curveToRelative(1.45f, 0f, 2.72f, 0.83f, 3.34f, 2.04f)
                arcTo(6.05f, 6.05f, 0f, false, false, 11f, 5f)
                curveTo(8.6f, 5f, 6.87f, 6.3f, 6.25f, 8.29f)
                lineToRelative(-0.07f, 0.21f)
                lineToRelative(-0.04f, 0.19f)
                lineToRelative(-0.17f, 0.03f)
                arcToRelative(3.73f, 3.73f, 0f, false, false, -2.71f, 2.26f)
                arcToRelative(2.62f, 2.62f, 0f, false, true, 1.2f, -4.86f)
                horizontalLineToRelative(0.22f)
                arcTo(3.77f, 3.77f, 0f, false, true, 8.39f, 3f)
                close()
            }
        }.build()
        return _WeatherThunderstorm20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherThunderstorm20: ImageVector? = null
