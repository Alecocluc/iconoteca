package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSqualls24: ImageVector
    get() {
        if (_WeatherSqualls24 != null) {
            return _WeatherSqualls24!!
        }
        _WeatherSqualls24 = ImageVector.Builder(
            name = "WeatherSqualls24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.08f, 6.88f)
                arcTo(4.07f, 4.07f, 0f, false, true, 11.98f, 4f)
                arcToRelative(4f, 4f, 0f, true, true, 0.03f, 8f)
                horizontalLineTo(2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(12f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.03f, -5f)
                curveToRelative(-1.13f, 0f, -2.13f, 0.74f, -2.46f, 1.82f)
                lineToRelative(-0.04f, 0.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.44f, -0.44f)
                lineToRelative(0.05f, -0.15f)
                close()
                moveToRelative(8.2f, 5.13f)
                arcToRelative(2.93f, 2.93f, 0f, false, true, 5.71f, 0.92f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -2.99f, 3f)
                horizontalLineToRelative(-1.3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.45f, 4f)
                horizontalLineToRelative(-0.13f)
                curveToRelative(-0.97f, 0f, -1.86f, -0.55f, -2.29f, -1.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.67f)
                curveToRelative(0.18f, 0.35f, 0.55f, 0.58f, 0.95f, 0.58f)
                horizontalLineToRelative(0.13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(19f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.07f)
                arcToRelative(1.43f, 1.43f, 0f, false, false, -2.79f, -0.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.48f)
                close()
            }
        }.build()
        return _WeatherSqualls24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls24: ImageVector? = null
