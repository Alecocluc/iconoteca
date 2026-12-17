package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherPartlyCloudyNight24: ImageVector
    get() {
        if (_WeatherPartlyCloudyNight24 != null) {
            return _WeatherPartlyCloudyNight24!!
        }
        _WeatherPartlyCloudyNight24 = ImageVector.Builder(
            name = "WeatherPartlyCloudyNight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8.01f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.63f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.37f)
                horizontalLineTo(7.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.37f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 8.01f)
                close()
                moveToRelative(-6.41f, -4f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, 4.47f, 3.26f)
                curveToRelative(-1.98f, 0.57f, -3.4f, 2f, -4f, 3.95f)
                lineToRelative(-0.06f, 0.25f)
                lineToRelative(-0.06f, 0.23f)
                lineToRelative(-0.2f, 0.04f)
                curveToRelative(-1.15f, 0.24f, -2.14f, 0.9f, -2.81f, 1.82f)
                lineToRelative(-0.16f, -0.09f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -1.64f, -1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.37f, -1.13f)
                curveToRelative(1.64f, -0.6f, 2.53f, -1.25f, 3.03f, -2.22f)
                curveToRelative(0.55f, -1.05f, 0.66f, -2.17f, 0.29f, -3.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.77f, -0.92f)
                close()
            }
        }.build()
        return _WeatherPartlyCloudyNight24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherPartlyCloudyNight24: ImageVector? = null
