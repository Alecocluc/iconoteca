package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gravatar: ImageVector
    get() {
        if (_Gravatar != null) {
            return _Gravatar!!
        }
        _Gravatar = ImageVector.Builder(
            name = "Gravatar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-1.326f, 0f, -2.4f, 1.074f, -2.4f, 2.4f)
                verticalLineToRelative(8.4f)
                curveToRelative(0f, 1.324f, 1.074f, 2.398f, 2.4f, 2.398f)
                reflectiveCurveToRelative(2.4f, -1.074f, 2.4f, -2.398f)
                verticalLineTo(5.21f)
                curveToRelative(2.795f, 0.99f, 4.799f, 3.654f, 4.799f, 6.789f)
                curveToRelative(0f, 3.975f, -3.225f, 7.199f, -7.199f, 7.199f)
                reflectiveCurveTo(4.801f, 15.975f, 4.801f, 12f)
                curveToRelative(0f, -1.989f, 0.805f, -3.789f, 2.108f, -5.091f)
                curveToRelative(0.938f, -0.938f, 0.938f, -2.458f, 0f, -3.396f)
                reflectiveCurveToRelative(-2.458f, -0.938f, -3.396f, 0f)
                curveTo(1.344f, 5.686f, 0f, 8.686f, 0f, 12f)
                curveToRelative(0f, 6.627f, 5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
            }
        }.build()
        return _Gravatar!!
    }

@Suppress("ObjectPropertyName")
private var _Gravatar: ImageVector? = null
