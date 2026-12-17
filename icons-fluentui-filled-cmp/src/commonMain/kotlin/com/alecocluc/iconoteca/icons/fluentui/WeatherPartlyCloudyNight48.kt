package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherPartlyCloudyNight48: ImageVector
    get() {
        if (_WeatherPartlyCloudyNight48 != null) {
            return _WeatherPartlyCloudyNight48!!
        }
        _WeatherPartlyCloudyNight48 = ImageVector.Builder(
            name = "WeatherPartlyCloudyNight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 16.01f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(15.39f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveToRelative(0.52f, -5.1f, 4.12f, -9.26f, 10.45f, -9.26f)
                close()
                moveToRelative(-12.82f, -8f)
                arcToRelative(10.12f, 10.12f, 0f, false, true, 8.95f, 6.53f)
                arcToRelative(11.46f, 11.46f, 0f, false, false, -8.03f, 8.05f)
                lineToRelative(-0.1f, 0.33f)
                lineToRelative(-0.1f, 0.48f)
                lineToRelative(-0.42f, 0.08f)
                arcToRelative(9.35f, 9.35f, 0f, false, false, -5.62f, 3.63f)
                lineToRelative(-0.3f, -0.17f)
                arcToRelative(10.12f, 10.12f, 0f, false, true, -3.3f, -3.03f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 21.64f)
                curveToRelative(3.28f, -1.17f, 5.05f, -2.5f, 6.07f, -4.43f)
                curveToRelative(1.1f, -2.1f, 1.3f, -4.35f, 0.57f, -7.35f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13.18f, 8f)
                close()
            }
        }.build()
        return _WeatherPartlyCloudyNight48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherPartlyCloudyNight48: ImageVector? = null
