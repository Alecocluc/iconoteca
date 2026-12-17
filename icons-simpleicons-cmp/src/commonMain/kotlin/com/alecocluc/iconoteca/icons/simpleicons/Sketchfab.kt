package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sketchfab: ImageVector
    get() {
        if (_Sketchfab != null) {
            return _Sketchfab!!
        }
        _Sketchfab = ImageVector.Builder(
            name = "Sketchfab",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.3f, 0f)
                arcTo(11.983f, 11.983f, 0f, false, false, 0.037f, 11f)
                arcToRelative(13.656f, 13.656f, 0f, false, false, 0f, 2f)
                arcToRelative(11.983f, 11.983f, 0f, false, false, 11.29f, 11f)
                horizontalLineToRelative(1.346f)
                arcToRelative(12.045f, 12.045f, 0f, false, false, 11.3f, -11.36f)
                arcToRelative(13.836f, 13.836f, 0f, false, false, 0f, -1.7f)
                arcTo(12.049f, 12.049f, 0f, false, false, 12.674f, 0f)
                close()
                moveTo(15f, 6.51f)
                lineToRelative(2.99f, 1.74f)
                reflectiveCurveToRelative(-6.064f, 3.24f, -6.084f, 3.24f)
                reflectiveCurveTo(5.812f, 8.27f, 5.8f, 8.26f)
                lineToRelative(2.994f, -1.77f)
                lineToRelative(2.992f, -1.76f)
                close()
                moveToRelative(-6.476f, 5.126f)
                lineTo(11f, 13f)
                verticalLineToRelative(5.92f)
                lineToRelative(-2.527f, -1.4f)
                lineToRelative(-2.46f, -1.43f)
                verticalLineToRelative(-5.76f)
                close()
                moveToRelative(9.461f, 1.572f)
                verticalLineToRelative(2.924f)
                lineTo(15.5f, 17.574f)
                lineTo(13f, 19.017f)
                verticalLineToRelative(-6.024f)
                lineToRelative(2.489f, -1.345f)
                lineToRelative(2.5f, -1.355f)
                close()
            }
        }.build()
        return _Sketchfab!!
    }

@Suppress("ObjectPropertyName")
private var _Sketchfab: ImageVector? = null
