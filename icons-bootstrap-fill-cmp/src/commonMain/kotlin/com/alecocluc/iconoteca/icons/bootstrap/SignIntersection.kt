package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.SignIntersection: ImageVector
    get() {
        if (_SignIntersection != null) {
            return _SignIntersection!!
        }
        _SignIntersection = ImageVector.Builder(
            name = "SignIntersection",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.05f, 0.435f)
                curveToRelative(-0.58f, -0.58f, -1.52f, -0.58f, -2.1f, 0f)
                lineTo(0.436f, 6.95f)
                curveToRelative(-0.58f, 0.58f, -0.58f, 1.519f, 0f, 2.098f)
                lineToRelative(6.516f, 6.516f)
                curveToRelative(0.58f, 0.58f, 1.519f, 0.58f, 2.098f, 0f)
                lineToRelative(6.516f, -6.516f)
                curveToRelative(0.58f, -0.58f, 0.58f, -1.519f, 0f, -2.098f)
                close()
                moveTo(7.25f, 4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3.25f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(8.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(8.75f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(3.25f)
                close()
            }
        }.build()
        return _SignIntersection!!
    }

@Suppress("ObjectPropertyName")
private var _SignIntersection: ImageVector? = null
