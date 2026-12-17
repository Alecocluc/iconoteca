package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherThunderstorm48: ImageVector
    get() {
        if (_WeatherThunderstorm48 != null) {
            return _WeatherThunderstorm48!!
        }
        _WeatherThunderstorm48 = ImageVector.Builder(
            name = "WeatherThunderstorm48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.36f, 25.4f)
                curveToRelative(0.7f, 0.57f, 0.84f, 1.59f, 0.34f, 2.33f)
                lineToRelative(-0.1f, 0.13f)
                lineToRelative(-2.16f, 2.64f)
                horizontalLineToRelative(4.8f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 1.44f, 2.76f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-7.5f, 9f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.78f, -2.11f)
                lineToRelative(0.1f, -0.13f)
                lineTo(26.5f, 34f)
                horizontalLineToRelative(-4.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.44f, -2.74f)
                lineToRelative(0.08f, -0.11f)
                lineToRelative(4.5f, -5.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.47f, -0.25f)
                close()
                moveTo(26f, 10.02f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineToRelative(-3.06f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.3f, -5.5f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(0.07f, -0.14f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -6.27f, -4f)
                lineToRelative(-4.5f, 5.51f)
                lineToRelative(-0.14f, 0.17f)
                lineToRelative(-0.1f, 0.15f)
                arcToRelative(3.77f, 3.77f, 0f, false, false, -0.17f, 3.8f)
                horizontalLineToRelative(-3.06f)
                arcToRelative(7.37f, 7.37f, 0f, false, true, -0.24f, -14.72f)
                horizontalLineToRelative(0.4f)
                curveToRelative(0.53f, -5.1f, 4.12f, -9.26f, 10.46f, -9.26f)
                close()
                moveTo(20f, 4f)
                arcToRelative(9.43f, 9.43f, 0f, false, true, 7.78f, 4.1f)
                curveTo(27.2f, 8.04f, 26.61f, 8f, 26f, 8f)
                curveToRelative(-6.08f, 0f, -10.48f, 3.44f, -11.96f, 8.62f)
                lineToRelative(-0.08f, 0.29f)
                lineToRelative(-0.12f, 0.48f)
                lineToRelative(-0.41f, 0.07f)
                curveToRelative(-3.22f, 0.68f, -5.84f, 3f, -6.91f, 6.07f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 4.04f, -11.74f)
                horizontalLineToRelative(0.14f)
                arcTo(9.44f, 9.44f, 0f, false, true, 20f, 4f)
                close()
            }
        }.build()
        return _WeatherThunderstorm48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherThunderstorm48: ImageVector? = null
