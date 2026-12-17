package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherBlowingSnow20: ImageVector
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
                moveTo(4f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(9.75f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.18f, 2.61f)
                lineToRelative(-0.06f, 0.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.19f)
                lineToRelative(0.06f, -0.3f)
                arcTo(2.25f, 2.25f, 0f, true, true, 9.75f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(7.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveTo(15.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.5f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                curveToRelative(-0.62f, 0f, -1.15f, -0.45f, -1.25f, -1.05f)
                verticalLineToRelative(-0.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0.16f)
                lineToRelative(0.01f, 0.03f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, 4.49f, -0.36f)
                curveToRelative(0f, -0.46f, -0.14f, -0.9f, -0.38f, -1.25f)
                horizontalLineToRelative(1.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-7.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(16f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _WeatherBlowingSnow20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherBlowingSnow20: ImageVector? = null
