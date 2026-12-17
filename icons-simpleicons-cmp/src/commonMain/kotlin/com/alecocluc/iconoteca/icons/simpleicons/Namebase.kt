package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Namebase: ImageVector
    get() {
        if (_Namebase != null) {
            return _Namebase!!
        }
        _Namebase = ImageVector.Builder(
            name = "Namebase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.0978f, 2.406f)
                curveToRelative(0f, 1.3288f, -1.0516f, 2.406f, -2.3488f, 2.406f)
                reflectiveCurveToRelative(-2.3487f, -1.0772f, -2.3487f, -2.406f)
                reflectiveCurveTo(19.4519f, 0f, 20.7491f, 0f)
                reflectiveCurveToRelative(2.3487f, 1.0772f, 2.3487f, 2.406f)
                close()
                moveToRelative(-11.5089f, 0.5415f)
                curveTo(5.6868f, 2.9475f, 0.9022f, 7.8488f, 0.9022f, 13.8948f)
                verticalLineTo(24f)
                horizontalLineToRelative(6.5764f)
                verticalLineTo(13.8948f)
                curveToRelative(0f, -2.3254f, 1.8403f, -4.2105f, 4.1103f, -4.2105f)
                reflectiveCurveToRelative(4.1103f, 1.8851f, 4.1103f, 4.2105f)
                verticalLineTo(24f)
                horizontalLineToRelative(6.5764f)
                verticalLineTo(13.8948f)
                curveToRelative(0f, -6.046f, -4.7846f, -10.9473f, -10.6867f, -10.9473f)
                close()
            }
        }.build()
        return _Namebase!!
    }

@Suppress("ObjectPropertyName")
private var _Namebase: ImageVector? = null
