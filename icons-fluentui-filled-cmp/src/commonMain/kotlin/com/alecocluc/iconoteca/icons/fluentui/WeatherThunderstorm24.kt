package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherThunderstorm24: ImageVector
    get() {
        if (_WeatherThunderstorm24 != null) {
            return _WeatherThunderstorm24!!
        }
        _WeatherThunderstorm24 = ImageVector.Builder(
            name = "WeatherThunderstorm24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.76f, 13.2f)
                curveToRelative(0.3f, 0.28f, 0.33f, 0.75f, 0.06f, 1.06f)
                lineTo(12.7f, 15.5f)
                horizontalLineToRelative(2.28f)
                curveToRelative(0.63f, 0f, 0.98f, 0.73f, 0.59f, 1.22f)
                lineToRelative(-3.21f, 4.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.18f, -0.94f)
                lineTo(13.42f, 17f)
                horizontalLineToRelative(-2.4f)
                curveToRelative(-0.65f, 0f, -0.99f, -0.77f, -0.56f, -1.25f)
                lineToRelative(2.24f, -2.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                close()
                moveTo(13f, 5f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.58f, -2.5f)
                horizontalLineToRelative(-0.13f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.9f, -1.9f)
                lineToRelative(-2.23f, 2.48f)
                arcTo(1.73f, 1.73f, 0f, false, false, 9.44f, 17f)
                horizontalLineTo(7.7f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 5f)
                close()
                moveToRelative(-3f, -3f)
                curveToRelative(1.62f, 0f, 3.05f, 0.82f, 3.9f, 2.06f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.9f, -0.05f)
                curveToRelative(-3f, 0f, -5.17f, 1.68f, -5.94f, 4.21f)
                lineTo(7f, 8.46f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.2f, 0.04f)
                arcToRelative(4.68f, 4.68f, 0f, false, false, -3.46f, 3.04f)
                arcTo(3.28f, 3.28f, 0f, false, true, 5.1f, 5.9f)
                horizontalLineToRelative(0.25f)
                arcTo(4.72f, 4.72f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _WeatherThunderstorm24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherThunderstorm24: ImageVector? = null
