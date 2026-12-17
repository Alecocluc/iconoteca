package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.SignOut: ImageVector
    get() {
        if (_SignOut != null) {
            return _SignOut!!
        }
        _SignOut = ImageVector.Builder(
            name = "SignOut",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 13.5f)
                curveTo(10f, 13.776f, 9.776f, 14f, 9.5f, 14f)
                horizontalLineTo(4.5f)
                curveTo(3.119f, 14f, 2f, 12.881f, 2f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(2f, 2.119f, 3.119f, 1f, 4.5f, 1f)
                horizontalLineTo(9.5f)
                curveTo(9.776f, 1f, 10f, 1.224f, 10f, 1.5f)
                curveTo(10f, 1.776f, 9.776f, 2f, 9.5f, 2f)
                horizontalLineTo(4.5f)
                curveTo(3.672f, 2f, 3f, 2.672f, 3f, 3.5f)
                verticalLineTo(11.5f)
                curveTo(3f, 12.328f, 3.672f, 13f, 4.5f, 13f)
                horizontalLineTo(9.5f)
                curveTo(9.776f, 13f, 10f, 13.224f, 10f, 13.5f)
                close()
                moveTo(13.854f, 7.148f)
                lineTo(10.854f, 4.148f)
                curveTo(10.659f, 3.953f, 10.342f, 3.953f, 10.147f, 4.148f)
                curveTo(9.952f, 4.343f, 9.952f, 4.66f, 10.147f, 4.855f)
                lineTo(12.293f, 7.001f)
                horizontalLineTo(5.5f)
                curveTo(5.224f, 7.001f, 5f, 7.225f, 5f, 7.501f)
                curveTo(5f, 7.777f, 5.224f, 8.001f, 5.5f, 8.001f)
                horizontalLineTo(12.293f)
                lineTo(10.147f, 10.147f)
                curveTo(9.952f, 10.342f, 9.952f, 10.659f, 10.147f, 10.854f)
                curveTo(10.342f, 11.049f, 10.659f, 11.049f, 10.854f, 10.854f)
                lineTo(13.854f, 7.854f)
                curveTo(14.049f, 7.659f, 14.049f, 7.343f, 13.854f, 7.148f)
                close()
            }
        }.build()
        return _SignOut!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut: ImageVector? = null
