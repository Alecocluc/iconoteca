package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHailNight24: ImageVector
    get() {
        if (_WeatherHailNight24 != null) {
            return _WeatherHailNight24!!
        }
        _WeatherHailNight24 = ImageVector.Builder(
            name = "WeatherHailNight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-3.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveTo(13f, 6f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineTo(7.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, -3.88f, 3.9f)
                curveToRelative(0f, 0.35f, -0.31f, 0.63f, -0.68f, 0.63f)
                horizontalLineToRelative(-0.69f)
                curveToRelative(-1.26f, 0f, -2.28f, 1f, -2.28f, 2.24f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, 2.28f, 2.24f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.26f, 0f, 2.29f, -1f, 2.29f, -2.24f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, -2.29f, -2.24f)
                horizontalLineToRelative(-0.69f)
                curveToRelative(-0.36f, 0f, -0.68f, -0.28f, -0.68f, -0.63f)
                curveToRelative(0f, -2.29f, -1.8f, -3.9f, -3.88f, -3.9f)
                close()
                moveTo(6.6f, 2f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, 4.47f, 3.27f)
                curveToRelative(-0.5f, 0.14f, -0.96f, 0.34f, -1.39f, 0.58f)
                arcTo(3.55f, 3.55f, 0f, false, false, 7.48f, 3.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -0.62f, 3.61f)
                lineToRelative(-0.12f, 0.22f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -2.71f, 2.3f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 1.06f, 0.61f)
                curveToRelative(-0.45f, 0.3f, -0.84f, 0.69f, -1.16f, 1.12f)
                lineToRelative(-0.16f, -0.08f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -1.64f, -1.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.37f, -1.13f)
                curveToRelative(1.64f, -0.59f, 2.53f, -1.25f, 3.03f, -2.21f)
                curveToRelative(0.55f, -1.06f, 0.66f, -2.18f, 0.29f, -3.68f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.59f, 2f)
                close()
            }
        }.build()
        return _WeatherHailNight24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHailNight24: ImageVector? = null
