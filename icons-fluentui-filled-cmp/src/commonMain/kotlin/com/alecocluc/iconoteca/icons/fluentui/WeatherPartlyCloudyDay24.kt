package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherPartlyCloudyDay24: ImageVector
    get() {
        if (_WeatherPartlyCloudyDay24 != null) {
            return _WeatherPartlyCloudyDay24!!
        }
        _WeatherPartlyCloudyDay24 = ImageVector.Builder(
            name = "WeatherPartlyCloudyDay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineTo(7.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 8f)
                close()
                moveToRelative(-8.63f, 4.16f)
                curveToRelative(0.14f, 0.35f, 0f, 0.75f, -0.32f, 0.94f)
                lineToRelative(-0.09f, 0.04f)
                lineToRelative(-0.92f, 0.39f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.34f)
                lineToRelative(0.1f, -0.05f)
                lineToRelative(0.92f, -0.38f)
                curveToRelative(0.38f, -0.16f, 0.82f, 0.02f, 0.98f, 0.4f)
                close()
                moveToRelative(6.48f, -4.83f)
                lineToRelative(-0.17f, 0.06f)
                curveToRelative(-1.78f, 0.63f, -3.06f, 2f, -3.61f, 3.82f)
                lineToRelative(-0.07f, 0.25f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.2f, 0.04f)
                curveToRelative(-0.61f, 0.12f, -1.18f, 0.37f, -1.68f, 0.71f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 5.8f, -5.12f)
                close()
                moveToRelative(-7.9f, 0.03f)
                lineToRelative(0.1f, 0.04f)
                lineToRelative(0.92f, 0.38f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3.5f, 9.2f)
                lineToRelative(-0.1f, -0.04f)
                lineToRelative(-0.93f, -0.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.47f, -1.42f)
                close()
                moveToRelative(3.8f, -2.99f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(0.39f, 0.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, 0.67f)
                lineToRelative(-0.04f, -0.1f)
                lineToRelative(-0.38f, -0.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.67f)
                close()
                moveToRelative(4.36f, -0.31f)
                curveToRelative(0.35f, 0.14f, 0.53f, 0.52f, 0.44f, 0.87f)
                lineToRelative(-0.03f, 0.1f)
                lineToRelative(-0.39f, 0.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.47f)
                lineToRelative(0.04f, -0.1f)
                lineToRelative(0.38f, -0.93f)
                curveToRelative(0.16f, -0.38f, 0.6f, -0.56f, 0.98f, -0.4f)
                close()
            }
        }.build()
        return _WeatherPartlyCloudyDay24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherPartlyCloudyDay24: ImageVector? = null
