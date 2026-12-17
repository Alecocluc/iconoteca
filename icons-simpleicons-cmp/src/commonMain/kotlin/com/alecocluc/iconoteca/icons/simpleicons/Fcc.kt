package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fcc: ImageVector
    get() {
        if (_Fcc != null) {
            return _Fcc!!
        }
        _Fcc = ImageVector.Builder(
            name = "Fcc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.412f, 17.587f)
                arcTo(7.89f, 7.89f, 0f, false, true, 10.268f, 6.414f)
                arcToRelative(7.867f, 7.867f, 0f, false, true, 11.144f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 0.839f, 0.996f)
                lineTo(24f, 6.116f)
                arcToRelative(10.03f, 10.03f, 0f, false, false, -8.16f, -4.196f)
                curveToRelative(-5.19f, 0f, -9.458f, 3.942f, -9.996f, 9.002f)
                horizontalLineToRelative(-3.82f)
                verticalLineTo(4.328f)
                horizontalLineTo(6.78f)
                lineTo(8.508f, 1.92f)
                horizontalLineTo(0f)
                verticalLineToRelative(20.16f)
                lineToRelative(2.024f, -1.488f)
                verticalLineTo(13.08f)
                horizontalLineToRelative(3.82f)
                curveToRelative(0.538f, 5.059f, 4.806f, 9f, 9.996f, 9f)
                arcTo(10.03f, 10.03f, 0f, false, false, 24f, 17.884f)
                lineToRelative(-1.749f, -1.296f)
                arcToRelative(8f, 8f, 0f, false, true, -0.84f, 0.999f)
                moveToRelative(-5.57f, -9.205f)
                arcToRelative(3.61f, 3.61f, 0f, false, true, 2.97f, 1.572f)
                lineToRelative(1.752f, -1.296f)
                arcToRelative(5.77f, 5.77f, 0f, false, false, -4.723f, -2.456f)
                curveToRelative(-3.194f, 0f, -5.782f, 2.595f, -5.782f, 5.798f)
                reflectiveCurveToRelative(2.588f, 5.796f, 5.782f, 5.797f)
                arcToRelative(5.77f, 5.77f, 0f, false, false, 4.723f, -2.455f)
                lineToRelative(-1.751f, -1.296f)
                arcToRelative(3.61f, 3.61f, 0f, true, true, -2.972f, -5.664f)
            }
        }.build()
        return _Fcc!!
    }

@Suppress("ObjectPropertyName")
private var _Fcc: ImageVector? = null
