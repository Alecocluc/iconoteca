package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnow24: ImageVector
    get() {
        if (_WeatherSnow24 != null) {
            return _WeatherSnow24!!
        }
        _WeatherSnow24 = ImageVector.Builder(
            name = "WeatherSnow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 18.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-6.75f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(12f, 4f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.63f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.37f)
                horizontalLineTo(6.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.37f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, -3.88f, 3.89f)
                curveToRelative(0f, 0.36f, -0.32f, 0.64f, -0.68f, 0.64f)
                horizontalLineToRelative(-0.7f)
                curveToRelative(-1.25f, 0f, -2.27f, 1f, -2.27f, 2.23f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, 2.28f, 2.24f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.26f, 0f, 2.28f, -1f, 2.28f, -2.24f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, -2.28f, -2.23f)
                horizontalLineToRelative(-0.69f)
                curveToRelative(-0.36f, 0f, -0.68f, -0.28f, -0.68f, -0.64f)
                curveToRelative(0f, -2.29f, -1.8f, -3.9f, -3.88f, -3.9f)
                close()
            }
        }.build()
        return _WeatherSnow24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnow24: ImageVector? = null
