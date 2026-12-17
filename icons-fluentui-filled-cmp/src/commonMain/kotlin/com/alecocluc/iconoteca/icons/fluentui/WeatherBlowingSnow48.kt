package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherBlowingSnow48: ImageVector
    get() {
        if (_WeatherBlowingSnow48 != null) {
            return _WeatherBlowingSnow48!!
        }
        _WeatherBlowingSnow48 = ImageVector.Builder(
            name = "WeatherBlowingSnow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.5f, 6f)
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
                moveTo(17.5f, 42f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(10f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(38.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _WeatherBlowingSnow48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherBlowingSnow48: ImageVector? = null
