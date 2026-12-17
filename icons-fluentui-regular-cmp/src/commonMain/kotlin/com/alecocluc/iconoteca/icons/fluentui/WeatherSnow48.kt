package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnow48: ImageVector
    get() {
        if (_WeatherSnow48 != null) {
            return _WeatherSnow48!!
        }
        _WeatherSnow48 = ImageVector.Builder(
            name = "WeatherSnow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 36f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(15f, 34f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(24f, 8f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(13.39f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(14.07f, 12.16f, 17.66f, 8f, 24f, 8f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -7.97f, 8.2f)
                curveToRelative(0f, 0.76f, -0.66f, 1.35f, -1.41f, 1.35f)
                horizontalLineTo(13.2f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, 4.72f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, 4.73f)
                horizontalLineToRelative(21.6f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, -4.73f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, -4.72f)
                horizontalLineToRelative(-1.42f)
                curveToRelative(-0.75f, 0f, -1.4f, -0.59f, -1.4f, -1.34f)
                arcTo(8f, 8f, 0f, false, false, 24f, 10.5f)
                close()
            }
        }.build()
        return _WeatherSnow48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnow48: ImageVector? = null
