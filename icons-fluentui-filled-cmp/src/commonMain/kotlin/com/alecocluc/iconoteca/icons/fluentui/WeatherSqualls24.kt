package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSqualls24: ImageVector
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
                moveTo(7.75f, 6.19f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 3.98f, -2.69f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, 0.02f, 8.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(8.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -0.02f, -4.5f)
                arcTo(2.3f, 2.3f, 0f, false, false, 9.6f, 6.93f)
                lineToRelative(-0.17f, 0.44f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -0.74f)
                lineToRelative(0.18f, -0.44f)
                close()
                moveToRelative(8.05f, 5.5f)
                arcToRelative(3.18f, 3.18f, 0f, false, true, 6.2f, 1f)
                verticalLineToRelative(0.06f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-1f)
                curveToRelative(0.16f, 0.38f, 0.25f, 0.8f, 0.25f, 1.25f)
                verticalLineToRelative(0.07f)
                arcToRelative(3.18f, 3.18f, 0f, false, true, -6.2f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.9f, -0.64f)
                arcToRelative(1.18f, 1.18f, 0f, false, false, 2.3f, -0.36f)
                verticalLineToRelative(-0.07f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(15.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-0.07f)
                arcToRelative(1.18f, 1.18f, 0f, false, false, -2.3f, -0.36f)
                arcToRelative(1f, 1f, 0f, false, true, -1.9f, -0.64f)
                close()
            }
        }.build()
        return _WeatherSqualls24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls24: ImageVector? = null
