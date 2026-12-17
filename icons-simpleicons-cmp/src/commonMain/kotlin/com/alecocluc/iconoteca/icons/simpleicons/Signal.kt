package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Signal: ImageVector
    get() {
        if (_Signal != null) {
            return _Signal!!
        }
        _Signal = ImageVector.Builder(
            name = "Signal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                quadToRelative(-0.934f, 0f, -1.83f, 0.139f)
                lineToRelative(0.17f, 1.111f)
                arcToRelative(11f, 11f, 0f, false, true, 3.32f, 0f)
                lineToRelative(0.172f, -1.111f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                moveTo(9.152f, 0.34f)
                arcTo(12f, 12f, 0f, false, false, 5.77f, 1.742f)
                lineToRelative(0.584f, 0.961f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, 3.066f, -1.27f)
                close()
                moveToRelative(5.696f, 0f)
                lineToRelative(-0.268f, 1.094f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, 3.066f, 1.27f)
                lineToRelative(0.584f, -0.962f)
                arcTo(12f, 12f, 0f, false, false, 14.848f, 0.34f)
                moveTo(12f, 2.25f)
                arcToRelative(9.75f, 9.75f, 0f, false, false, -8.539f, 14.459f)
                curveToRelative(0.074f, 0.134f, 0.1f, 0.292f, 0.064f, 0.441f)
                lineToRelative(-1.013f, 4.338f)
                lineToRelative(4.338f, -1.013f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.441f, 0.064f)
                arcTo(9.7f, 9.7f, 0f, false, false, 12f, 21.75f)
                curveToRelative(5.385f, 0f, 9.75f, -4.365f, 9.75f, -9.75f)
                reflectiveCurveTo(17.385f, 2.25f, 12f, 2.25f)
                moveToRelative(-7.092f, 0.068f)
                arcToRelative(12f, 12f, 0f, false, false, -2.59f, 2.59f)
                lineToRelative(0.909f, 0.664f)
                arcToRelative(11f, 11f, 0f, false, true, 2.345f, -2.345f)
                close()
                moveToRelative(14.184f, 0f)
                lineToRelative(-0.664f, 0.909f)
                arcToRelative(11f, 11f, 0f, false, true, 2.345f, 2.345f)
                lineToRelative(0.909f, -0.664f)
                arcToRelative(12f, 12f, 0f, false, false, -2.59f, -2.59f)
                moveTo(1.742f, 5.77f)
                arcTo(12f, 12f, 0f, false, false, 0.34f, 9.152f)
                lineToRelative(1.094f, 0.268f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, 1.269f, -3.066f)
                close()
                moveToRelative(20.516f, 0f)
                lineToRelative(-0.961f, 0.584f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, 1.27f, 3.066f)
                lineToRelative(1.093f, -0.268f)
                arcToRelative(12f, 12f, 0f, false, false, -1.402f, -3.383f)
                moveTo(0.138f, 10.168f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                quadToRelative(0f, 0.934f, 0.139f, 1.83f)
                lineToRelative(1.111f, -0.17f)
                arcTo(11f, 11f, 0f, false, true, 1.125f, 12f)
                quadToRelative(0f, -0.848f, 0.125f, -1.66f)
                close()
                moveToRelative(23.723f, 0.002f)
                lineToRelative(-1.111f, 0.17f)
                quadToRelative(0.125f, 0.812f, 0.125f, 1.66f)
                curveToRelative(0f, 0.848f, -0.042f, 1.12f, -0.125f, 1.66f)
                lineToRelative(1.111f, 0.172f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, 0f, -3.662f)
                moveTo(1.434f, 14.58f)
                lineToRelative(-1.094f, 0.268f)
                arcToRelative(12f, 12f, 0f, false, false, 0.96f, 2.591f)
                lineToRelative(-0.265f, 1.14f)
                lineToRelative(1.096f, 0.255f)
                lineToRelative(0.36f, -1.539f)
                lineToRelative(-0.188f, -0.365f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, -0.87f, -2.35f)
                moveToRelative(21.133f, 0f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, -1.27f, 3.067f)
                lineToRelative(0.962f, 0.584f)
                arcToRelative(12f, 12f, 0f, false, false, 1.402f, -3.383f)
                close()
                moveToRelative(-1.793f, 3.848f)
                arcToRelative(11f, 11f, 0f, false, true, -2.345f, 2.345f)
                lineToRelative(0.664f, 0.909f)
                arcToRelative(12f, 12f, 0f, false, false, 2.59f, -2.59f)
                close()
                moveToRelative(-19.959f, 1.1f)
                lineTo(0.357f, 21.48f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 2.162f, 2.161f)
                lineToRelative(1.954f, -0.455f)
                lineToRelative(-0.256f, -1.095f)
                lineToRelative(-1.953f, 0.455f)
                arcToRelative(0.675f, 0.675f, 0f, false, true, -0.81f, -0.81f)
                lineToRelative(0.454f, -1.954f)
                close()
                moveToRelative(16.832f, 1.769f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, -3.066f, 1.27f)
                lineToRelative(0.268f, 1.093f)
                arcToRelative(12f, 12f, 0f, false, false, 3.382f, -1.402f)
                close()
                moveToRelative(-10.94f, 0.213f)
                lineToRelative(-1.54f, 0.36f)
                lineToRelative(0.256f, 1.095f)
                lineToRelative(1.139f, -0.266f)
                curveToRelative(0.814f, 0.415f, 1.683f, 0.74f, 2.591f, 0.961f)
                lineToRelative(0.268f, -1.094f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, -2.35f, -0.869f)
                close()
                moveToRelative(3.634f, 1.24f)
                lineToRelative(-0.172f, 1.111f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, 3.662f, 0f)
                lineToRelative(-0.17f, -1.111f)
                quadToRelative(-0.812f, 0.125f, -1.66f, 0.125f)
                arcToRelative(11f, 11f, 0f, false, true, -1.66f, -0.125f)
            }
        }.build()
        return _Signal!!
    }

@Suppress("ObjectPropertyName")
private var _Signal: ImageVector? = null
