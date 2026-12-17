package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon12: ImageVector
    get() {
        if (_WeatherMoon12 != null) {
            return _WeatherMoon12!!
        }
        _WeatherMoon12 = ImageVector.Builder(
            name = "WeatherMoon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.04f, 1f)
                arcToRelative(5f, 5f, 0f, true, true, -4.52f, 7.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.72f)
                horizontalLineTo(2f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, -5.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.72f)
                close()
                moveToRelative(0.75f, 1.08f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, -3.96f, 6.35f)
                arcToRelative(4f, 4f, 0f, true, false, 3.96f, -6.35f)
                close()
            }
        }.build()
        return _WeatherMoon12!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon12: ImageVector? = null
