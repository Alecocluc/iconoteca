package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherCloudy48: ImageVector
    get() {
        if (_WeatherCloudy48 != null) {
            return _WeatherCloudy48!!
        }
        _WeatherCloudy48 = ImageVector.Builder(
            name = "WeatherCloudy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 14.02f)
                curveToRelative(6.34f, 0f, 9.94f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(15.39f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveToRelative(0.52f, -5.1f, 4.12f, -9.26f, 10.45f, -9.26f)
                close()
                moveTo(20f, 8f)
                curveToRelative(3.23f, 0f, 6.1f, 1.63f, 7.8f, 4.12f)
                curveToRelative(-0.58f, -0.07f, -1.18f, -0.1f, -1.8f, -0.1f)
                curveToRelative(-6.08f, 0f, -10.48f, 3.44f, -11.96f, 8.61f)
                lineToRelative(-0.08f, 0.3f)
                lineToRelative(-0.12f, 0.47f)
                lineToRelative(-0.4f, 0.07f)
                curveToRelative(-3.22f, 0.68f, -5.84f, 3f, -6.91f, 6.06f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 4.03f, -11.74f)
                horizontalLineToRelative(0.15f)
                arcTo(9.44f, 9.44f, 0f, false, true, 20f, 8f)
                close()
            }
        }.build()
        return _WeatherCloudy48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherCloudy48: ImageVector? = null
