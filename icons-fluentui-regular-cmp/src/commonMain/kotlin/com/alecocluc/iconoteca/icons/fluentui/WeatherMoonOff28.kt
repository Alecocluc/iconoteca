package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoonOff28: ImageVector
    get() {
        if (_WeatherMoonOff28 != null) {
            return _WeatherMoonOff28!!
        }
        _WeatherMoonOff28 = ImageVector.Builder(
            name = "WeatherMoonOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(10.4f, 10.4f)
                curveToRelative(-0.9f, 1.34f, -2.23f, 2.4f, -3.73f, 3.24f)
                arcToRelative(22.06f, 22.06f, 0f, false, true, -5.32f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.47f, 1.1f)
                arcToRelative(12f, 12f, 0f, false, false, 18.6f, 2.73f)
                lineToRelative(3.02f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(17.35f, 19.47f)
                arcToRelative(10.49f, 10.49f, 0f, false, true, -15.69f, -1.58f)
                arcToRelative(22.45f, 22.45f, 0f, false, false, 4.68f, -1.88f)
                arcToRelative(12.18f, 12.18f, 0f, false, false, 4.08f, -3.47f)
                lineToRelative(6.93f, 6.93f)
                close()
                moveToRelative(-6.76f, -11f)
                lineToRelative(1.22f, 1.22f)
                curveToRelative(0.95f, -2.95f, 0.73f, -5.97f, 0.27f, -8.24f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 7.16f, 15.67f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(12f, 12f, 0f, false, false, -9.16f, -18.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.8f, 0.93f)
                curveToRelative(0.52f, 2.05f, 0.91f, 4.92f, 0.21f, 7.72f)
                close()
            }
        }.build()
        return _WeatherMoonOff28!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff28: ImageVector? = null
