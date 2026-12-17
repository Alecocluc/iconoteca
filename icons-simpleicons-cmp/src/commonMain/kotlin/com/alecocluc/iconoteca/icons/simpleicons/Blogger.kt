package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Blogger: ImageVector
    get() {
        if (_Blogger != null) {
            return _Blogger!!
        }
        _Blogger = ImageVector.Builder(
            name = "Blogger",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.976f, 24f)
                horizontalLineTo(2.026f)
                curveTo(0.9f, 24f, 0f, 23.1f, 0f, 21.976f)
                verticalLineTo(2.026f)
                curveTo(0f, 0.9f, 0.9f, 0f, 2.025f, 0f)
                horizontalLineTo(22.05f)
                curveTo(23.1f, 0f, 24f, 0.9f, 24f, 2.025f)
                verticalLineToRelative(19.95f)
                curveTo(24f, 23.1f, 23.1f, 24f, 21.976f, 24f)
                close()
                moveTo(12f, 3.975f)
                horizontalLineTo(9f)
                curveToRelative(-2.775f, 0f, -5.025f, 2.25f, -5.025f, 5.025f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.774f, 2.25f, 5.024f, 5.025f, 5.024f)
                horizontalLineToRelative(6f)
                curveToRelative(2.774f, 0f, 5.024f, -2.25f, 5.024f, -5.024f)
                verticalLineToRelative(-3.975f)
                curveToRelative(0f, -0.6f, -0.45f, -1.05f, -1.05f, -1.05f)
                horizontalLineTo(18f)
                curveToRelative(-0.524f, 0f, -0.976f, -0.45f, -0.976f, -0.976f)
                curveToRelative(0f, -2.776f, -2.25f, -5.026f, -5.024f, -5.026f)
                close()
                moveToRelative(3.074f, 12f)
                horizontalLineTo(9f)
                curveToRelative(-0.525f, 0f, -0.975f, -0.45f, -0.975f, -0.975f)
                reflectiveCurveToRelative(0.45f, -0.976f, 0.975f, -0.976f)
                horizontalLineToRelative(6.074f)
                curveToRelative(0.526f, 0f, 0.977f, 0.45f, 0.977f, 0.976f)
                reflectiveCurveToRelative(-0.45f, 0.976f, -0.975f, 0.976f)
                close()
                moveToRelative(-2.55f, -7.95f)
                curveToRelative(0.527f, 0f, 0.976f, 0.45f, 0.976f, 0.975f)
                reflectiveCurveToRelative(-0.45f, 0.975f, -0.975f, 0.975f)
                horizontalLineToRelative(-3.6f)
                curveToRelative(-0.525f, 0f, -0.976f, -0.45f, -0.976f, -0.975f)
                reflectiveCurveToRelative(0.45f, -0.975f, 0.975f, -0.975f)
                horizontalLineToRelative(3.6f)
                close()
            }
        }.build()
        return _Blogger!!
    }

@Suppress("ObjectPropertyName")
private var _Blogger: ImageVector? = null
