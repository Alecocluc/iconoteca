package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TimeAndWeather24: ImageVector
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
                moveTo(12f, 19.01f)
                curveToRelative(0.38f, 0f, 0.69f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.49f, 0.1f)
                verticalLineToRelative(-1.6f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6.02f, -2.07f)
                lineTo(19.08f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(16.96f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
                moveToRelative(-10.99f, 0f)
                curveToRelative(0.3f, 0.29f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.06f, 1.06f)
                arcTo(0.75f, 0.75f, 0f, true, true, 4.91f, 18f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(12f, 6.47f)
                arcToRelative(5.53f, 5.53f, 0f, true, true, 0f, 11.05f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, 0f, -11.05f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.03f, 4.03f, 0f, true, false, 0f, 8.05f)
                arcToRelative(4.03f, 4.03f, 0f, false, false, 0f, -8.05f)
                close()
                moveTo(11.25f, 9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.38f, 0f, 0.7f, 0.29f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.27f, 0.7f, -0.64f, 0.75f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.64f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(9.74f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(10f, 2.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(1.6f)
                close()
                moveToRelative(-17f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(1.6f)
                close()
                moveToRelative(1.64f, -6.37f)
                lineToRelative(0.08f, 0.07f)
                lineTo(7.03f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 1.13f)
                lineToRelative(-0.09f, -0.07f)
                lineTo(4.91f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                close()
                moveToRelative(13.19f, 0.07f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-1.06f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, -0.97f)
                lineToRelative(0.08f, -0.09f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(12f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-1.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TimeAndWeather24!!
    }

@Suppress("ObjectPropertyName")
private var _TimeAndWeather24: ImageVector? = null
