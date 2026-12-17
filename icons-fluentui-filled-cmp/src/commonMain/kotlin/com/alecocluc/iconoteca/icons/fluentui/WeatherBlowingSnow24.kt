package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherBlowingSnow24: ImageVector
    get() {
        if (_WeatherBlowingSnow24 != null) {
            return _WeatherBlowingSnow24!!
        }
        _WeatherBlowingSnow24 = ImageVector.Builder(
            name = "WeatherBlowingSnow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.55f, 3.5f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, -4.03f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.4f)
                curveToRelative(0.2f, -0.99f, 1.06f, -1.7f, 2.07f, -1.7f)
                horizontalLineToRelative(0.2f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0f, -8.5f)
                horizontalLineToRelative(-0.2f)
                close()
                moveToRelative(7.27f, 6f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -3.02f, 2.18f)
                arcToRelative(1f, 1f, 0f, false, false, 1.9f, 0.64f)
                arcToRelative(1.18f, 1.18f, 0f, false, true, 2.3f, 0.36f)
                verticalLineToRelative(0.07f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(11.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(0.07f)
                arcToRelative(1.18f, 1.18f, 0f, false, true, -2.3f, 0.36f)
                arcToRelative(1f, 1f, 0f, false, false, -1.9f, 0.64f)
                arcToRelative(3.18f, 3.18f, 0f, false, false, 6.2f, -1f)
                verticalLineToRelative(-0.07f)
                curveToRelative(0f, -0.44f, -0.09f, -0.87f, -0.25f, -1.25f)
                horizontalLineToRelative(1f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-0.07f)
                arcToRelative(3.18f, 3.18f, 0f, false, false, -3.18f, -3.18f)
                close()
                moveTo(4f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(10.25f, 20f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(19f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _WeatherBlowingSnow24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherBlowingSnow24: ImageVector? = null
