package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Volkswagen: ImageVector
    get() {
        if (_Volkswagen != null) {
            return _Volkswagen!!
        }
        _Volkswagen = ImageVector.Builder(
            name = "Volkswagen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.36f, 0f, 0f, 5.36f, 0f, 12f)
                reflectiveCurveTo(5.36f, 24f, 12f, 24f)
                reflectiveCurveTo(24f, 18.64f, 24f, 12f)
                reflectiveCurveTo(18.64f, 0f, 12f, 0f)
                moveTo(12f, 1.41f)
                curveTo(13.2f, 1.41f, 14.36f, 1.63f, 15.43f, 2f)
                lineTo(12.13f, 9.13f)
                curveTo(12.09f, 9.17f, 12.09f, 9.26f, 12f, 9.26f)
                reflectiveCurveTo(11.91f, 9.17f, 11.87f, 9.13f)
                lineTo(8.57f, 2f)
                curveTo(9.64f, 1.63f, 10.8f, 1.42f, 12f, 1.42f)
                moveTo(6.9f, 2.74f)
                lineTo(10.72f, 10.97f)
                curveTo(10.8f, 11.14f, 10.89f, 11.19f, 11f, 11.19f)
                horizontalLineTo(13f)
                curveTo(13.12f, 11.19f, 13.2f, 11.14f, 13.29f, 10.97f)
                lineTo(17.06f, 2.74f)
                curveTo(18.64f, 3.64f, 20f, 4.93f, 20.96f, 6.47f)
                lineTo(15.6f, 16.84f)
                curveTo(15.56f, 16.93f, 15.5f, 16.97f, 15.47f, 16.97f)
                curveTo(15.39f, 16.97f, 15.39f, 16.89f, 15.34f, 16.84f)
                lineTo(13.29f, 12.3f)
                curveTo(13.2f, 12.13f, 13.12f, 12.09f, 13f, 12.09f)
                horizontalLineTo(11f)
                curveTo(10.89f, 12.09f, 10.8f, 12.13f, 10.71f, 12.3f)
                lineTo(8.66f, 16.84f)
                curveTo(8.61f, 16.89f, 8.62f, 16.97f, 8.53f, 16.97f)
                curveTo(8.44f, 16.97f, 8.44f, 16.89f, 8.4f, 16.84f)
                lineTo(3f, 6.47f)
                curveTo(3.94f, 4.93f, 5.32f, 3.64f, 6.9f, 2.74f)
                moveTo(2.06f, 8.53f)
                lineTo(8.23f, 20.53f)
                curveTo(8.31f, 20.7f, 8.4f, 20.83f, 8.62f, 20.83f)
                curveTo(8.83f, 20.83f, 8.91f, 20.7f, 9f, 20.53f)
                lineTo(11.87f, 14.14f)
                curveTo(11.91f, 14.06f, 11.96f, 14f, 12f, 14f)
                curveTo(12.09f, 14f, 12.09f, 14.1f, 12.13f, 14.14f)
                lineTo(15.04f, 20.53f)
                curveTo(15.13f, 20.7f, 15.21f, 20.83f, 15.43f, 20.83f)
                curveTo(15.64f, 20.83f, 15.73f, 20.7f, 15.81f, 20.53f)
                lineTo(22f, 8.53f)
                curveTo(22.37f, 9.6f, 22.59f, 10.76f, 22.59f, 12f)
                curveTo(22.54f, 17.79f, 17.79f, 22.59f, 12f, 22.59f)
                curveTo(6.21f, 22.59f, 1.46f, 17.79f, 1.46f, 12f)
                curveTo(1.46f, 10.8f, 1.67f, 9.65f, 2.06f, 8.53f)
                close()
            }
        }.build()
        return _Volkswagen!!
    }

@Suppress("ObjectPropertyName")
private var _Volkswagen: ImageVector? = null
