package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Teal: ImageVector
    get() {
        if (_Teal != null) {
            return _Teal!!
        }
        _Teal = ImageVector.Builder(
            name = "Teal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.069f, 2.334f)
                verticalLineToRelative(4.129f)
                horizontalLineToRelative(7.897f)
                arcToRelative(3.168f, 3.168f, 0f, false, true, 2.25f, 0.947f)
                curveToRelative(0.596f, 0.604f, 0.932f, 1.425f, 0.933f, 2.281f)
                lineToRelative(0.008f, 4.244f)
                verticalLineToRelative(3.61f)
                horizontalLineTo(7.253f)
                arcTo(3.17f, 3.17f, 0f, false, true, 5f, 16.598f)
                arcToRelative(3.251f, 3.251f, 0f, false, true, -0.932f, -2.283f)
                verticalLineTo(6.463f)
                horizontalLineTo(0f)
                verticalLineToRelative(8.014f)
                curveToRelative(0f, 0.944f, 0.184f, 1.879f, 0.541f, 2.752f)
                arcToRelative(7.193f, 7.193f, 0f, false, false, 1.537f, 2.332f)
                arcToRelative(7.074f, 7.074f, 0f, false, false, 2.301f, 1.558f)
                curveToRelative(0.86f, 0.362f, 1.783f, 0.547f, 2.714f, 0.547f)
                horizontalLineToRelative(4.723f)
                arcToRelative(3.32f, 3.32f, 0f, false, false, 2.365f, -0.992f)
                curveToRelative(0.627f, -0.636f, 0.98f, -1.498f, 0.98f, -2.397f)
                verticalLineToRelative(-0.732f)
                horizontalLineToRelative(8.824f)
                lineToRelative(-2.328f, -2.283f)
                lineTo(24f, 12.965f)
                horizontalLineToRelative(-6.309f)
                arcToRelative(5.802f, 5.802f, 0f, false, false, 2.191f, -2.884f)
                arcToRelative(5.893f, 5.893f, 0f, false, false, 0.071f, -3.639f)
                arcToRelative(5.819f, 5.819f, 0f, false, false, -2.075f, -2.971f)
                arcToRelative(5.685f, 5.685f, 0f, false, false, -3.411f, -1.137f)
                horizontalLineTo(4.069f)
                close()
                moveToRelative(6.707f, 6.137f)
                curveToRelative(-1.212f, 0f, -2.194f, 0.997f, -2.194f, 2.225f)
                curveToRelative(0f, 1.229f, 0.982f, 2.225f, 2.194f, 2.225f)
                reflectiveCurveToRelative(2.194f, -0.996f, 2.194f, -2.225f)
                curveToRelative(0f, -1.228f, -0.982f, -2.225f, -2.194f, -2.225f)
                close()
            }
        }.build()
        return _Teal!!
    }

@Suppress("ObjectPropertyName")
private var _Teal: ImageVector? = null
