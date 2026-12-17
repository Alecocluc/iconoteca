package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlebigquery: ImageVector
    get() {
        if (_Googlebigquery != null) {
            return _Googlebigquery!!
        }
        _Googlebigquery = ImageVector.Builder(
            name = "Googlebigquery",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.676f, 10.595f)
                horizontalLineToRelative(2.052f)
                verticalLineToRelative(5.244f)
                arcToRelative(5.892f, 5.892f, 0f, false, true, -2.052f, -2.088f)
                verticalLineToRelative(-3.156f)
                close()
                moveToRelative(18.179f, 10.836f)
                arcToRelative(0.504f, 0.504f, 0f, false, true, 0f, 0.708f)
                lineToRelative(-1.716f, 1.716f)
                arcToRelative(0.504f, 0.504f, 0f, false, true, -0.708f, 0f)
                lineToRelative(-4.248f, -4.248f)
                arcToRelative(0.206f, 0.206f, 0f, false, true, -0.007f, -0.007f)
                curveToRelative(-0.02f, -0.02f, -0.028f, -0.045f, -0.043f, -0.066f)
                arcToRelative(10.736f, 10.736f, 0f, false, true, -6.334f, 2.065f)
                curveTo(4.835f, 21.599f, 0f, 16.764f, 0f, 10.799f)
                reflectiveCurveTo(4.835f, 0f, 10.8f, 0f)
                reflectiveCurveToRelative(10.799f, 4.835f, 10.799f, 10.8f)
                curveToRelative(0f, 2.369f, -0.772f, 4.553f, -2.066f, 6.333f)
                curveToRelative(0.025f, 0.017f, 0.052f, 0.028f, 0.074f, 0.05f)
                lineToRelative(4.248f, 4.248f)
                close()
                moveToRelative(-5.028f, -10.632f)
                arcToRelative(8.015f, 8.015f, 0f, true, false, -8.028f, 8.028f)
                horizontalLineToRelative(0.024f)
                arcToRelative(8.016f, 8.016f, 0f, false, false, 8.004f, -8.028f)
                close()
                moveToRelative(-4.86f, 4.98f)
                arcToRelative(6.002f, 6.002f, 0f, false, false, 2.04f, -2.184f)
                verticalLineToRelative(-1.764f)
                horizontalLineToRelative(-2.04f)
                verticalLineToRelative(3.948f)
                close()
                moveToRelative(-4.5f, 0.948f)
                curveToRelative(0.442f, 0.057f, 0.887f, 0.08f, 1.332f, 0.072f)
                curveToRelative(0.4f, 0.025f, 0.8f, 0.025f, 1.2f, 0f)
                verticalLineTo(7.692f)
                horizontalLineTo(9.468f)
                verticalLineToRelative(9.035f)
                close()
            }
        }.build()
        return _Googlebigquery!!
    }

@Suppress("ObjectPropertyName")
private var _Googlebigquery: ImageVector? = null
