package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSqualls20: ImageVector
    get() {
        if (_WeatherSqualls20 != null) {
            return _WeatherSqualls20!!
        }
        _WeatherSqualls20 = ImageVector.Builder(
            name = "WeatherSqualls20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.07f, 5.81f)
                arcTo(3.5f, 3.5f, 0f, true, true, 9.5f, 10f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineTo(9.5f)
                arcToRelative(2f, 2f, 0f, true, false, -1.96f, -2.4f)
                lineToRelative(-0.05f, 0.3f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 6.1f)
                lineToRelative(0.06f, -0.29f)
                close()
                moveToRelative(7.29f, 3.54f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, 4.64f, 1.1f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-0.92f)
                arcToRelative(2.37f, 2.37f, 0f, false, true, -2.2f, 3.25f)
                curveToRelative(-0.8f, 0f, -1.55f, -0.4f, -1.99f, -1.06f)
                lineToRelative(-0.01f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.24f, -0.83f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 1.61f, -0.48f)
                curveToRelative(0f, -0.49f, -0.4f, -0.88f, -0.88f, -0.88f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(15.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.05f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -1.8f, -0.43f)
                lineToRelative(-0.03f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, -0.68f)
                lineToRelative(0.03f, -0.06f)
                close()
            }
        }.build()
        return _WeatherSqualls20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls20: ImageVector? = null
