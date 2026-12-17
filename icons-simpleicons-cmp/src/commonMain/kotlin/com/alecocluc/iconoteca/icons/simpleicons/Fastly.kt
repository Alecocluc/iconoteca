package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fastly: ImageVector
    get() {
        if (_Fastly != null) {
            return _Fastly!!
        }
        _Fastly = ImageVector.Builder(
            name = "Fastly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.919f, 3.036f)
                verticalLineTo(1.3f)
                horizontalLineToRelative(0.632f)
                verticalLineTo(0f)
                horizontalLineTo(9.377f)
                verticalLineToRelative(1.3f)
                horizontalLineToRelative(0.631f)
                verticalLineToRelative(1.749f)
                arcToRelative(10.572f, 10.572f, 0f, false, false, -8.575f, 10.384f)
                curveTo(1.433f, 19.275f, 6.17f, 24f, 12f, 24f)
                curveToRelative(5.842f, 0f, 10.567f, -4.737f, 10.567f, -10.567f)
                curveToRelative(0f, -5.186f, -3.729f, -9.486f, -8.648f, -10.397f)
                close()
                moveToRelative(-1.628f, 15.826f)
                verticalLineToRelative(-0.607f)
                horizontalLineToRelative(-0.619f)
                verticalLineToRelative(0.607f)
                curveToRelative(-2.757f, -0.158f, -4.955f, -2.38f, -5.101f, -5.137f)
                horizontalLineToRelative(0.607f)
                verticalLineToRelative(-0.62f)
                horizontalLineToRelative(-0.607f)
                arcToRelative(5.436f, 5.436f, 0f, false, true, 5.101f, -5.089f)
                verticalLineToRelative(0.607f)
                horizontalLineToRelative(0.62f)
                verticalLineToRelative(-0.607f)
                arcToRelative(5.435f, 5.435f, 0f, false, true, 5.137f, 5.114f)
                horizontalLineToRelative(-0.607f)
                verticalLineToRelative(0.619f)
                horizontalLineToRelative(0.607f)
                arcToRelative(5.444f, 5.444f, 0f, false, true, -5.138f, 5.113f)
                close()
                moveToRelative(2.26f, -7.712f)
                lineToRelative(-0.39f, -0.389f)
                lineToRelative(-1.979f, 1.725f)
                arcToRelative(0.912f, 0.912f, 0f, false, false, -0.316f, -0.06f)
                curveToRelative(-0.534f, 0f, -0.971f, 0.448f, -0.971f, 0.995f)
                curveToRelative(0f, 0.547f, 0.437f, 0.996f, 0.971f, 0.996f)
                curveToRelative(0.535f, 0f, 0.972f, -0.45f, 0.972f, -0.996f)
                arcToRelative(0.839f, 0.839f, 0f, false, false, -0.049f, -0.304f)
                close()
            }
        }.build()
        return _Fastly!!
    }

@Suppress("ObjectPropertyName")
private var _Fastly: ImageVector? = null
