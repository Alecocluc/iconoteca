package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherBlowingSnow20: ImageVector
    get() {
        if (_WeatherBlowingSnow20 != null) {
            return _WeatherBlowingSnow20!!
        }
        _WeatherBlowingSnow20 = ImageVector.Builder(
            name = "WeatherBlowingSnow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.43f, 2.81f)
                lineToRelative(-0.06f, 0.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.48f, 0.29f)
                lineToRelative(0.05f, -0.3f)
                arcTo(2f, 2f, 0f, true, true, 9.5f, 8.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineTo(9.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(6.05f, 5f)
                curveToRelative(-0.93f, 0f, -1.78f, 0.52f, -2.19f, 1.35f)
                lineToRelative(-0.03f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.34f, 0.68f)
                lineToRelative(0.03f, -0.07f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, 1.8f, 0.43f)
                verticalLineToRelative(0.05f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(12.38f)
                arcToRelative(0.88f, 0.88f, 0f, true, true, 0f, 1.75f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, -0.74f, -0.39f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.24f, 0.83f)
                lineToRelative(0.01f, 0.02f)
                arcTo(2.38f, 2.38f, 0f, false, false, 14.6f, 13f)
                horizontalLineToRelative(0.91f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-0.05f)
                curveTo(18f, 9.1f, 16.9f, 8f, 15.55f, 8f)
                close()
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(8f, -10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _WeatherBlowingSnow20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherBlowingSnow20: ImageVector? = null
