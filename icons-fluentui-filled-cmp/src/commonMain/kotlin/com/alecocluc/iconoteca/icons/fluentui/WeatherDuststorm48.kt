package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherDuststorm48: ImageVector
    get() {
        if (_WeatherDuststorm48 != null) {
            return _WeatherDuststorm48!!
        }
        _WeatherDuststorm48 = ImageVector.Builder(
            name = "WeatherDuststorm48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(15.5f, -7f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -8.5f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 5.5f, 5.5f)
                horizontalLineToRelative(-17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(14.9f, 12f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.3f, 4.92f)
                lineToRelative(-0.06f, 0.22f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.92f, 0.72f)
                lineToRelative(0.05f, -0.2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 37.4f, 21f)
                horizontalLineToRelative(0.09f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                horizontalLineToRelative(-32f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineTo(30f)
                arcToRelative(3f, 3f, 0f, true, true, -2.77f, 4.15f)
                lineToRelative(-0.1f, -0.23f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.76f, 1.16f)
                lineToRelative(0.1f, 0.23f)
                arcTo(6f, 6f, 0f, true, false, 35.2f, 31f)
                horizontalLineToRelative(2.3f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(17f, 39f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(19f, -28f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _WeatherDuststorm48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDuststorm48: ImageVector? = null
