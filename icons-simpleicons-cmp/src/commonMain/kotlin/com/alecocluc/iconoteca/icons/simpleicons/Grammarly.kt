package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Grammarly: ImageVector
    get() {
        if (_Grammarly != null) {
            return _Grammarly!!
        }
        _Grammarly = ImageVector.Builder(
            name = "Grammarly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                horizontalLineTo(0.032f)
                verticalLineTo(12f)
                curveToRelative(0f, -3.314f, 1.341f, -6.314f, 3.504f, -8.486f)
                curveTo(5.703f, 1.344f, 8.694f, 0f, 12f, 0f)
                curveToRelative(3.305f, 0f, 6.297f, 1.344f, 8.463f, 3.514f)
                curveToRelative(2.164f, 2.172f, 3.505f, 5.172f, 3.505f, 8.486f)
                reflectiveCurveToRelative(-1.338f, 6.314f, -3.505f, 8.486f)
                curveTo(18.297f, 22.656f, 15.305f, 24f, 12f, 24f)
                moveToRelative(2.889f, -13.137f)
                lineToRelative(-1.271f, 2.205f)
                horizontalLineToRelative(4.418f)
                curveToRelative(-0.505f, 2.882f, -3.018f, 5.078f, -6.036f, 5.078f)
                curveToRelative(-3.38f, 0f, -6.132f, -2.757f, -6.132f, -6.146f)
                reflectiveCurveTo(8.618f, 5.854f, 12f, 5.854f)
                curveToRelative(1.821f, 0f, 3.458f, 0.801f, 4.584f, 2.069f)
                lineToRelative(1.143f, -1.988f)
                curveToRelative(-1.493f, -1.418f, -3.506f, -2.29f, -5.725f, -2.29f)
                curveToRelative(-4.6f, 0f, -8.332f, 3.74f, -8.332f, 8.355f)
                reflectiveCurveToRelative(3.73f, 8.354f, 8.332f, 8.354f)
                curveToRelative(4.603f, 0f, 8.332f, -3.739f, 8.332f, -8.354f)
                curveToRelative(0f, -0.387f, -0.029f, -0.765f, -0.079f, -1.137f)
                close()
            }
        }.build()
        return _Grammarly!!
    }

@Suppress("ObjectPropertyName")
private var _Grammarly: ImageVector? = null
