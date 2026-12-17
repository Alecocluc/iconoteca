package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherDrizzle24: ImageVector
    get() {
        if (_WeatherDrizzle24 != null) {
            return _WeatherDrizzle24!!
        }
        _WeatherDrizzle24 = ImageVector.Builder(
            name = "WeatherDrizzle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.63f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.37f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.09f, 0.17f)
                lineToRelative(-1f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.24f, -0.84f)
                lineToRelative(0.56f, -0.83f)
                horizontalLineToRelative(-2.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.09f, 0.17f)
                lineToRelative(-1f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.24f, -0.84f)
                lineToRelative(0.56f, -0.83f)
                horizontalLineTo(8.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.09f, 0.17f)
                lineToRelative(-1f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.24f, -0.84f)
                lineToRelative(0.56f, -0.83f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.37f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 12f, 3f)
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
                moveTo(7.13f, 18.83f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.24f, 0.84f)
                lineToRelative(1f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.24f, -0.84f)
                lineToRelative(-1f, 1.5f)
                close()
                moveToRelative(4.2f, 1.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.2f, -1.04f)
                lineToRelative(1f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.24f, 0.84f)
                lineToRelative(-1f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0.2f)
                close()
            }
        }.build()
        return _WeatherDrizzle24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDrizzle24: ImageVector? = null
