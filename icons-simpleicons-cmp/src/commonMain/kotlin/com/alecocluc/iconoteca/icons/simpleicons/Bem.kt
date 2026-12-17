package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bem: ImageVector
    get() {
        if (_Bem != null) {
            return _Bem!!
        }
        _Bem = ImageVector.Builder(
            name = "Bem",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 5.163f)
                horizontalLineToRelative(5.61f)
                verticalLineToRelative(1.65f)
                horizontalLineTo(0f)
                close()
                moveToRelative(0f, -3.065f)
                horizontalLineToRelative(5.61f)
                verticalLineToRelative(1.65f)
                horizontalLineTo(0f)
                close()
                moveToRelative(10.067f, 6.106f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.65f)
                horizontalLineToRelative(9.69f)
                curveToRelative(1.06f, 0f, 3.536f, 0.024f, 4.455f, 1.51f)
                verticalLineToRelative(-0.92f)
                curveToRelative(-0.448f, -1.462f, -1.768f, -2.24f, -4.078f, -2.24f)
                close()
                moveToRelative(0.023f, 3.065f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.65f)
                horizontalLineToRelative(9.69f)
                curveToRelative(2.357f, 0f, 3.842f, 0.095f, 4.455f, 0.425f)
                verticalLineToRelative(-0.731f)
                curveToRelative(-0.471f, -1.155f, -2.451f, -1.344f, -4.055f, -1.344f)
                close()
                moveToRelative(-0.023f, 7.78f)
                horizontalLineTo(0f)
                verticalLineTo(17.4f)
                horizontalLineToRelative(9.69f)
                curveToRelative(1.06f, 0f, 3.536f, -0.024f, 4.455f, -1.509f)
                verticalLineToRelative(0.92f)
                curveToRelative(-0.448f, 1.461f, -1.768f, 2.24f, -4.078f, 2.24f)
                close()
                moveToRelative(0.023f, -3.065f)
                horizontalLineTo(0f)
                verticalLineToRelative(-1.65f)
                horizontalLineToRelative(9.69f)
                curveToRelative(2.357f, 0f, 3.842f, -0.094f, 4.455f, -0.424f)
                verticalLineToRelative(0.73f)
                curveToRelative(-0.471f, 1.156f, -2.451f, 1.344f, -4.055f, 1.344f)
                close()
                moveToRelative(6.507f, 5.918f)
                horizontalLineTo(24f)
                verticalLineToRelative(-1.014f)
                horizontalLineToRelative(-7.19f)
                curveToRelative(-0.637f, 0f, -2.146f, -0.023f, -2.688f, -0.896f)
                verticalLineToRelative(0.566f)
                curveToRelative(0.26f, 0.872f, 1.06f, 1.344f, 2.475f, 1.344f)
                close()
                moveToRelative(-0.023f, -1.863f)
                horizontalLineToRelative(7.403f)
                verticalLineToRelative(-1.013f)
                horizontalLineTo(16.81f)
                curveToRelative(-1.439f, 0f, -2.334f, -0.047f, -2.688f, -0.26f)
                verticalLineToRelative(0.448f)
                curveToRelative(0.283f, 0.708f, 1.485f, 0.825f, 2.452f, 0.825f)
                close()
            }
        }.build()
        return _Bem!!
    }

@Suppress("ObjectPropertyName")
private var _Bem: ImageVector? = null
