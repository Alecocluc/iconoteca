package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherPartlyCloudyNight20: ImageVector
    get() {
        if (_WeatherPartlyCloudyNight20 != null) {
            return _WeatherPartlyCloudyNight20!!
        }
        _WeatherPartlyCloudyNight20 = ImageVector.Builder(
            name = "WeatherPartlyCloudyNight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 18f, 13.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 15.13f, 16f)
                horizontalLineTo(6.87f)
                arcTo(2.82f, 2.82f, 0f, false, true, 4f, 13.24f)
                curveToRelative(0f, -1.47f, 1.2f, -2.67f, 2.7f, -2.76f)
                horizontalLineToRelative(0.23f)
                curveTo(7.13f, 8.55f, 8.53f, 7f, 11f, 7f)
                close()
                moveTo(5.84f, 3f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, 3.88f, 3.14f)
                arcToRelative(4.56f, 4.56f, 0f, false, false, -3.47f, 3.14f)
                lineToRelative(-0.07f, 0.22f)
                lineToRelative(-0.04f, 0.19f)
                lineToRelative(-0.17f, 0.03f)
                curveToRelative(-0.89f, 0.18f, -1.66f, 0.67f, -2.2f, 1.36f)
                lineToRelative(-0.28f, -0.15f)
                arcTo(4.24f, 4.24f, 0f, false, true, 2.1f, 9.66f)
                arcToRelative(0.63f, 0.63f, 0f, false, true, 0.3f, -0.95f)
                curveToRelative(1.38f, -0.49f, 2.12f, -1.04f, 2.55f, -1.85f)
                curveToRelative(0.46f, -0.89f, 0.55f, -1.82f, 0.24f, -3.08f)
                curveToRelative(-0.1f, -0.41f, 0.22f, -0.8f, 0.64f, -0.78f)
                close()
            }
        }.build()
        return _WeatherPartlyCloudyNight20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherPartlyCloudyNight20: ImageVector? = null
