package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Element: ImageVector
    get() {
        if (_Element != null) {
            return _Element!!
        }
        _Element = ImageVector.Builder(
            name = "Element",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(-1.314f, 4.715f)
                curveToRelative(3.289f, 0f, 5.956f, 2.66f, 5.956f, 5.943f)
                curveToRelative(0f, 0.484f, -0.394f, 0.877f, -0.879f, 0.877f)
                reflectiveCurveToRelative(-0.879f, -0.393f, -0.879f, -0.877f)
                curveToRelative(0f, -2.313f, -1.88f, -4.189f, -4.198f, -4.189f)
                curveToRelative(-0.486f, 0f, -0.879f, -0.393f, -0.879f, -0.877f)
                reflectiveCurveToRelative(0.392f, -0.877f, 0.879f, -0.877f)
                close()
                moveToRelative(-5.092f, 9.504f)
                curveToRelative(-0.486f, 0f, -0.879f, -0.394f, -0.879f, -0.877f)
                curveToRelative(0f, -3.283f, 2.666f, -5.945f, 5.956f, -5.945f)
                curveToRelative(0.485f, 0f, 0.879f, 0.393f, 0.879f, 0.877f)
                reflectiveCurveToRelative(-0.394f, 0.876f, -0.879f, 0.876f)
                curveToRelative(-2.319f, 0f, -4.198f, 1.877f, -4.198f, 4.191f)
                curveToRelative(0f, 0.484f, -0.395f, 0.878f, -0.879f, 0.878f)
                close()
                moveToRelative(7.735f, 5.067f)
                curveToRelative(-3.29f, 0f, -5.957f, -2.662f, -5.957f, -5.944f)
                curveToRelative(0f, -0.484f, 0.394f, -0.878f, 0.879f, -0.878f)
                reflectiveCurveToRelative(0.879f, 0.394f, 0.879f, 0.878f)
                curveToRelative(0f, 2.313f, 1.88f, 4.189f, 4.199f, 4.189f)
                curveToRelative(0.485f, 0f, 0.879f, 0.393f, 0.879f, 0.877f)
                curveToRelative(0f, 0.486f, -0.394f, 0.878f, -0.879f, 0.878f)
                close()
                moveToRelative(0f, -2.683f)
                curveToRelative(-0.485f, 0f, -0.88f, -0.393f, -0.88f, -0.876f)
                curveToRelative(0f, -0.484f, 0.395f, -0.878f, 0.88f, -0.878f)
                curveToRelative(2.318f, 0f, 4.199f, -1.876f, 4.199f, -4.19f)
                curveToRelative(0f, -0.484f, 0.393f, -0.877f, 0.879f, -0.877f)
                curveToRelative(0.485f, 0f, 0.879f, 0.393f, 0.879f, 0.877f)
                curveToRelative(0f, 3.282f, -2.667f, 5.944f, -5.957f, 5.944f)
                close()
            }
        }.build()
        return _Element!!
    }

@Suppress("ObjectPropertyName")
private var _Element: ImageVector? = null
