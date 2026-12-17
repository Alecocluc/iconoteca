package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.SignIn: ImageVector
    get() {
        if (_SignIn != null) {
            return _SignIn!!
        }
        _SignIn = ImageVector.Builder(
            name = "SignIn",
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
                moveTo(14.5f, 6.999f)
                horizontalLineTo(7.707f)
                lineTo(9.853f, 4.853f)
                curveTo(10.048f, 4.658f, 10.048f, 4.341f, 9.853f, 4.146f)
                curveTo(9.658f, 3.951f, 9.341f, 3.951f, 9.146f, 4.146f)
                lineTo(6.146f, 7.146f)
                curveTo(5.951f, 7.341f, 5.951f, 7.657f, 6.146f, 7.852f)
                lineTo(9.146f, 10.852f)
                curveTo(9.341f, 11.047f, 9.658f, 11.047f, 9.853f, 10.852f)
                curveTo(10.048f, 10.657f, 10.048f, 10.34f, 9.853f, 10.145f)
                lineTo(7.707f, 7.999f)
                horizontalLineTo(14.5f)
                curveTo(14.776f, 7.999f, 15f, 7.775f, 15f, 7.499f)
                curveTo(15f, 7.223f, 14.776f, 6.999f, 14.5f, 6.999f)
                close()
            }
        }.build()
        return _SignIn!!
    }

@Suppress("ObjectPropertyName")
private var _SignIn: ImageVector? = null
