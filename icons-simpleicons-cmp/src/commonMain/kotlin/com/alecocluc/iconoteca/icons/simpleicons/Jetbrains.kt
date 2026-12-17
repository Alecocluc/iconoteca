package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jetbrains: ImageVector
    get() {
        if (_Jetbrains != null) {
            return _Jetbrains!!
        }
        _Jetbrains = ImageVector.Builder(
            name = "Jetbrains",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.345f, 23.997f)
                arcTo(2.347f, 2.347f, 0f, false, true, 0f, 21.652f)
                verticalLineTo(10.988f)
                curveTo(0f, 9.665f, 0.535f, 8.37f, 1.473f, 7.433f)
                lineToRelative(5.965f, -5.961f)
                arcTo(5.01f, 5.01f, 0f, false, true, 10.989f, 0f)
                horizontalLineToRelative(10.666f)
                arcTo(2.347f, 2.347f, 0f, false, true, 24f, 2.345f)
                verticalLineToRelative(10.664f)
                arcToRelative(5.056f, 5.056f, 0f, false, true, -1.473f, 3.554f)
                lineToRelative(-5.965f, 5.965f)
                arcTo(5.017f, 5.017f, 0f, false, true, 13.007f, 24f)
                verticalLineToRelative(-0.003f)
                horizontalLineTo(2.345f)
                close()
                moveToRelative(8.969f, -6.854f)
                horizontalLineTo(5.486f)
                verticalLineToRelative(1.371f)
                horizontalLineToRelative(5.828f)
                verticalLineToRelative(-1.371f)
                close()
                moveTo(3.963f, 6.514f)
                horizontalLineToRelative(13.523f)
                verticalLineToRelative(13.519f)
                lineToRelative(4.257f, -4.257f)
                arcToRelative(3.936f, 3.936f, 0f, false, false, 1.146f, -2.767f)
                verticalLineTo(2.345f)
                curveToRelative(0f, -0.678f, -0.552f, -1.234f, -1.234f, -1.234f)
                horizontalLineTo(10.989f)
                arcToRelative(3.897f, 3.897f, 0f, false, false, -2.767f, 1.145f)
                lineTo(3.963f, 6.514f)
                close()
                moveToRelative(-0.192f, 0.192f)
                lineTo(2.256f, 8.22f)
                arcToRelative(3.944f, 3.944f, 0f, false, false, -1.145f, 2.768f)
                verticalLineToRelative(10.664f)
                curveToRelative(0f, 0.678f, 0.552f, 1.234f, 1.234f, 1.234f)
                horizontalLineToRelative(10.666f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 2.767f, -1.146f)
                lineToRelative(1.512f, -1.511f)
                horizontalLineTo(3.771f)
                verticalLineTo(6.706f)
                close()
            }
        }.build()
        return _Jetbrains!!
    }

@Suppress("ObjectPropertyName")
private var _Jetbrains: ImageVector? = null
