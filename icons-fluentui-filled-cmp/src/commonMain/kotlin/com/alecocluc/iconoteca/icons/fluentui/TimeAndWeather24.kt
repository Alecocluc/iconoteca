package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TimeAndWeather24: ImageVector
    get() {
        if (_TimeAndWeather24 != null) {
            return _TimeAndWeather24!!
        }
        _TimeAndWeather24 = ImageVector.Builder(
            name = "TimeAndWeather24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18.53f)
                arcToRelative(1f, 1f, 0f, false, true, 0.99f, 0.89f)
                verticalLineToRelative(1.57f)
                arcToRelative(1f, 1f, 0f, false, true, -1.99f, 0.11f)
                verticalLineToRelative(-1.57f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6.03f, -1.93f)
                lineToRelative(1.03f, 1.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                lineToRelative(-1.03f, -1.03f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.41f)
                close()
                moveToRelative(-10.66f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.41f)
                lineToRelative(-1.03f, 1.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.41f)
                lineToRelative(1.03f, -1.03f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                close()
                moveToRelative(4.64f, -10.13f)
                arcToRelative(5.52f, 5.52f, 0f, true, true, 0f, 11.05f)
                arcToRelative(5.52f, 5.52f, 0f, false, true, 0f, -11.05f)
                close()
                moveTo(11.25f, 9f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(3.1f)
                curveToRelative(0.05f, 0.34f, 0.32f, 0.6f, 0.65f, 0.65f)
                horizontalLineToRelative(2.2f)
                curveToRelative(0.33f, -0.05f, 0.6f, -0.31f, 0.64f, -0.64f)
                lineToRelative(0.01f, -0.1f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, -0.65f)
                horizontalLineTo(12f)
                verticalLineTo(9.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                close()
                moveToRelative(9.73f, 2.02f)
                arcToRelative(1f, 1f, 0f, false, true, 0.11f, 2f)
                horizontalLineToRelative(-1.57f)
                arcToRelative(1f, 1f, 0f, false, true, -0.11f, -2f)
                horizontalLineToRelative(1.57f)
                close()
                moveToRelative(-16.5f, -0.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3.02f)
                arcToRelative(1f, 1f, 0f, false, true, -0.11f, -2f)
                horizontalLineToRelative(1.57f)
                close()
                moveToRelative(1.77f, -6.12f)
                lineToRelative(0.1f, 0.09f)
                lineToRelative(1.02f, 1.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.5f)
                lineToRelative(-0.09f, -0.09f)
                lineToRelative(-1.03f, -1.03f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -1.5f)
                close()
                moveToRelative(12.81f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.09f, 1.32f)
                lineToRelative(-0.09f, 0.1f)
                lineToRelative(-1.03f, 1.02f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, -1.32f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(1.03f, -1.02f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.89f)
                verticalLineToRelative(1.57f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _TimeAndWeather24!!
    }

@Suppress("ObjectPropertyName")
private var _TimeAndWeather24: ImageVector? = null
