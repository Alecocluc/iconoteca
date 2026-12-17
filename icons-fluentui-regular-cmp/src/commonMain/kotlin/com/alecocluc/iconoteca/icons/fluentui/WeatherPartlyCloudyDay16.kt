package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherPartlyCloudyDay16: ImageVector
    get() {
        if (_WeatherPartlyCloudyDay16 != null) {
            return _WeatherPartlyCloudyDay16!!
        }
        _WeatherPartlyCloudyDay16 = ImageVector.Builder(
            name = "WeatherPartlyCloudyDay16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 7f)
                close()
                moveTo(5.53f, 9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.93f, 0f)
                horizontalLineToRelative(0.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.03f)
                close()
                moveTo(8.8f, 2.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.89f, -0.47f)
                lineToRelative(-0.42f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0.47f)
                lineToRelative(0.43f, -0.8f)
                close()
                moveTo(5f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.95f, 0.3f)
                lineToRelative(0.26f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.96f, -0.3f)
                lineToRelative(-0.27f, -0.87f)
                close()
                moveTo(6f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 2.29f, 1.06f)
                curveToRelative(-0.4f, 0.06f, -0.76f, 0.17f, -1.11f, 0.32f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 2.8f)
                curveToRelative(-0.32f, 0.1f, -0.62f, 0.26f, -0.9f, 0.46f)
                arcTo(3f, 3f, 0f, false, true, 6f, 4f)
                close()
                moveToRelative(-4.18f, 0.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.47f, 0.89f)
                lineToRelative(0.8f, 0.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.88f)
                lineToRelative(-0.8f, -0.43f)
                close()
                moveToRelative(0.42f, 4.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, -0.96f)
                lineTo(1.07f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.3f, 0.95f)
                lineToRelative(0.87f, -0.26f)
                close()
            }
        }.build()
        return _WeatherPartlyCloudyDay16!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherPartlyCloudyDay16: ImageVector? = null
