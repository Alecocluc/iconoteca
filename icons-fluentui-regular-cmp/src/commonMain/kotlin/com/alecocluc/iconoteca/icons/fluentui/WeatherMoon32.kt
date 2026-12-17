package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon32: ImageVector
    get() {
        if (_WeatherMoon32 != null) {
            return _WeatherMoon32!!
        }
        _WeatherMoon32 = ImageVector.Builder(
            name = "WeatherMoon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.17f, 4.2f)
                arcTo(12f, 12f, 0f, true, true, 5.22f, 22.95f)
                arcTo(14f, 14f, 0f, false, false, 17.17f, 4.2f)
                close()
                moveTo(4f, 21f)
                curveToRelative(-0.94f, 0f, -1.69f, 1.03f, -1.15f, 1.96f)
                arcTo(14f, 14f, 0f, true, false, 17.43f, 2.21f)
                curveToRelative(-0.8f, -0.14f, -1.5f, 0.23f, -1.88f, 0.79f)
                curveToRelative(-0.38f, 0.53f, -0.5f, 1.25f, -0.25f, 1.93f)
                arcTo(12f, 12f, 0f, false, true, 4f, 21f)
                close()
            }
        }.build()
        return _WeatherMoon32!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon32: ImageVector? = null
