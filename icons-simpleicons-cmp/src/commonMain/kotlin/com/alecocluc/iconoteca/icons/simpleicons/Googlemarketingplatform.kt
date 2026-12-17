package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlemarketingplatform: ImageVector
    get() {
        if (_Googlemarketingplatform != null) {
            return _Googlemarketingplatform!!
        }
        _Googlemarketingplatform = ImageVector.Builder(
            name = "Googlemarketingplatform",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(8.926f, 0f, 5.852f, 1.17f, 3.511f, 3.511f)
                curveToRelative(-4.37f, 4.371f, -4.66f, 11.299f, -0.869f, 16.01f)
                arcToRelative(3.138f, 3.138f, 0f, false, true, 0.719f, -3.314f)
                arcToRelative(3.138f, 3.138f, 0f, false, true, 3.672f, -0.56f)
                arcToRelative(6.163f, 6.163f, 0f, false, true, 9.324f, -8.004f)
                arcToRelative(2.921f, 2.921f, 0f, true, false, 4.132f, -4.132f)
                arcTo(11.968f, 11.968f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(9.36f, 4.481f)
                arcToRelative(3.138f, 3.138f, 0f, false, true, -0.72f, 3.313f)
                arcToRelative(3.138f, 3.138f, 0f, false, true, -3.672f, 0.56f)
                arcToRelative(6.165f, 6.165f, 0f, false, true, -0.61f, 8.003f)
                arcToRelative(2.921f, 2.921f, 0f, true, false, 4.131f, 4.132f)
                curveToRelative(4.37f, -4.37f, 4.66f, -11.298f, 0.87f, -16.008f)
                close()
                moveTo(5.576f, 15.501f)
                arcToRelative(2.92f, 2.92f, 0f, false, false, -2.922f, 2.922f)
                arcToRelative(2.92f, 2.92f, 0f, false, false, 2.922f, 2.922f)
                arcToRelative(2.92f, 2.92f, 0f, false, false, 2.922f, -2.922f)
                arcTo(2.92f, 2.92f, 0f, false, false, 5.577f, 15.5f)
                close()
                moveToRelative(10.07f, 1.467f)
                arcToRelative(6.168f, 6.168f, 0f, false, true, -7.293f, 0f)
                arcToRelative(3.14f, 3.14f, 0f, false, true, -0.56f, 3.672f)
                arcToRelative(3.136f, 3.136f, 0f, false, true, -3.314f, 0.718f)
                curveToRelative(4.376f, 3.523f, 10.665f, 3.523f, 15.04f, 0f)
                arcToRelative(3.136f, 3.136f, 0f, false, true, -3.313f, -0.718f)
                arcToRelative(3.138f, 3.138f, 0f, false, true, -0.56f, -3.672f)
                close()
            }
        }.build()
        return _Googlemarketingplatform!!
    }

@Suppress("ObjectPropertyName")
private var _Googlemarketingplatform: ImageVector? = null
