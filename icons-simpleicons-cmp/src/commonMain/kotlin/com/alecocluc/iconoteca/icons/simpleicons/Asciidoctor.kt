package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Asciidoctor: ImageVector
    get() {
        if (_Asciidoctor != null) {
            return _Asciidoctor!!
        }
        _Asciidoctor = ImageVector.Builder(
            name = "Asciidoctor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.0685f, 0f)
                horizontalLineTo(5.9318f)
                curveTo(2.6579f, 0f, 0f, 2.6578f, 0f, 5.9316f)
                verticalLineToRelative(12.1367f)
                curveTo(0f, 21.3421f, 2.658f, 24f, 5.9318f, 24f)
                horizontalLineToRelative(12.1367f)
                curveTo(21.3423f, 24f, 24f, 21.3421f, 24f, 18.0683f)
                verticalLineTo(5.9316f)
                curveTo(24f, 2.6578f, 21.3423f, 0f, 18.0685f, 0f)
                close()
                moveTo(10.708f, 15.4038f)
                horizontalLineTo(8.8102f)
                curveToRelative(-0.0018f, 0.0045f, -0.0031f, 0.009f, -0.005f, 0.0135f)
                lineTo(7.1986f, 19.282f)
                arcToRelative(0.5058f, 0.5058f, 0f, true, true, -0.934f, -0.3883f)
                lineToRelative(1.4507f, -3.49f)
                horizontalLineTo(4.8677f)
                arcToRelative(0.5058f, 0.5058f, 0f, true, true, 0f, -1.0113f)
                horizontalLineToRelative(5.8403f)
                arcToRelative(0.5058f, 0.5058f, 0f, true, true, 0f, 1.0113f)
                close()
                moveToRelative(7.9189f, 4.1647f)
                arcToRelative(0.5058f, 0.5058f, 0f, false, true, -0.6545f, -0.2886f)
                lineTo(12.6206f, 6.2306f)
                lineToRelative(-2.395f, 5.761f)
                horizontalLineToRelative(1.551f)
                arcToRelative(0.5058f, 0.5058f, 0f, true, true, 0f, 1.0113f)
                horizontalLineTo(5.9369f)
                arcToRelative(0.5058f, 0.5058f, 0f, true, true, 0f, -1.0113f)
                horizontalLineToRelative(3.194f)
                curveToRelative(0.0015f, -0.0038f, 0.0026f, -0.0075f, 0.0042f, -0.0112f)
                lineToRelative(3.0223f, -7.2693f)
                arcToRelative(0.5058f, 0.5058f, 0f, false, true, 0.457f, -0.3112f)
                arcToRelative(0.5058f, 0.5058f, 0f, false, true, 0.4774f, 0.3137f)
                lineTo(18.908f, 18.896f)
                arcToRelative(0.5058f, 0.5058f, 0f, false, true, -0.2812f, 0.6725f)
                close()
            }
        }.build()
        return _Asciidoctor!!
    }

@Suppress("ObjectPropertyName")
private var _Asciidoctor: ImageVector? = null
