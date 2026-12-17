package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherDuststorm24: ImageVector
    get() {
        if (_WeatherDuststorm24 != null) {
            return _WeatherDuststorm24!!
        }
        _WeatherDuststorm24 = ImageVector.Builder(
            name = "WeatherDuststorm24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(11.97f, 4f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, -3.9f, 2.88f)
                lineToRelative(-0.04f, 0.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.44f, 0.44f)
                lineToRelative(0.04f, -0.15f)
                arcToRelative(2.57f, 2.57f, 0f, false, true, 2.46f, -1.82f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0.03f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(12f)
                arcToRelative(4f, 4f, 0f, true, false, -0.03f, -8f)
                close()
                moveToRelative(7.1f, 6f)
                curveToRelative(-1.26f, 0f, -2.38f, 0.82f, -2.78f, 2.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, 0.48f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, 2.79f, 0.44f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-0.13f)
                curveToRelative(-0.4f, 0f, -0.77f, -0.23f, -0.95f, -0.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.34f, 0.67f)
                arcTo(2.56f, 2.56f, 0f, false, false, 15.12f, 20f)
                horizontalLineToRelative(0.13f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.45f, -4f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-0.07f)
                arcTo(2.93f, 2.93f, 0f, false, false, 19.07f, 10f)
                close()
                moveTo(9.5f, 20f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(20f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _WeatherDuststorm24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDuststorm24: ImageVector? = null
