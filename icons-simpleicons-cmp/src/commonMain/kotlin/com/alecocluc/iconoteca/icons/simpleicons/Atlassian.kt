package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Atlassian: ImageVector
    get() {
        if (_Atlassian != null) {
            return _Atlassian!!
        }
        _Atlassian = ImageVector.Builder(
            name = "Atlassian",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.12f, 11.084f)
                arcToRelative(0.683f, 0.683f, 0f, false, false, -1.16f, 0.126f)
                lineTo(0.075f, 22.974f)
                arcToRelative(0.703f, 0.703f, 0f, false, false, 0.63f, 1.018f)
                horizontalLineToRelative(8.19f)
                arcToRelative(0.678f, 0.678f, 0f, false, false, 0.63f, -0.39f)
                curveToRelative(1.767f, -3.65f, 0.696f, -9.203f, -2.406f, -12.52f)
                close()
                moveTo(11.434f, 0.386f)
                arcToRelative(15.515f, 15.515f, 0f, false, false, -0.906f, 15.317f)
                lineToRelative(3.95f, 7.9f)
                arcToRelative(0.703f, 0.703f, 0f, false, false, 0.628f, 0.388f)
                horizontalLineToRelative(8.19f)
                arcToRelative(0.703f, 0.703f, 0f, false, false, 0.63f, -1.017f)
                lineTo(12.63f, 0.38f)
                arcToRelative(0.664f, 0.664f, 0f, false, false, -1.196f, 0.006f)
                close()
            }
        }.build()
        return _Atlassian!!
    }

@Suppress("ObjectPropertyName")
private var _Atlassian: ImageVector? = null
