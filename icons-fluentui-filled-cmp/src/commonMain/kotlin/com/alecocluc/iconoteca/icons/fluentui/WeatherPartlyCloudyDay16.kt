package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherPartlyCloudyDay16: ImageVector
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
                moveTo(9f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.47f, 3f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-0.04f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9f, 6f)
                close()
                moveToRelative(-0.21f, -3.18f)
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
                moveTo(3f, 7f)
                curveToRelative(0f, 0.6f, 0.18f, 1.17f, 0.49f, 1.64f)
                curveToRelative(0.36f, -0.26f, 0.78f, -0.45f, 1.24f, -0.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.56f, -3.03f)
                arcTo(3f, 3f, 0f, false, false, 3f, 7f)
                close()
                moveTo(1.82f, 4.21f)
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
