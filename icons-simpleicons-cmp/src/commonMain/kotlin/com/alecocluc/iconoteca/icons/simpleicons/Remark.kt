package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Remark: ImageVector
    get() {
        if (_Remark != null) {
            return _Remark!!
        }
        _Remark = ImageVector.Builder(
            name = "Remark",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.204f, 18.089f)
                verticalLineTo(12.66f)
                quadToRelative(0f, -2.477f, 1.156f, -3.947f)
                quadToRelative(1.156f, -1.47f, 3.108f, -1.47f)
                quadToRelative(0.494f, 0f, 1.03f, 0.092f)
                quadToRelative(0.54f, 0.088f, 0.953f, 0.245f)
                verticalLineTo(5.976f)
                quadToRelative(-0.279f, -0.122f, -0.754f, -0.195f)
                quadToRelative(-0.478f, -0.073f, -1.007f, -0.073f)
                quadToRelative(-1.76f, 0f, -2.902f, 0.88f)
                quadToRelative(-1.144f, 0.881f, -1.458f, 2.497f)
                horizontalLineToRelative(-0.157f)
                verticalLineTo(6.01f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.186f)
                horizontalLineToRelative(2.737f)
                verticalLineTo(18.09f)
                close()
                moveToRelative(-3.959f, 0f)
                horizontalLineTo(8.04f)
                verticalLineToRelative(-1.187f)
                horizontalLineTo(0.245f)
                close()
                moveTo(19.1f, 7.109f)
                quadToRelative(1.604f, 0f, 2.507f, 1.095f)
                quadToRelative(0.904f, 1.091f, 0.904f, 3.02f)
                horizontalLineTo(15.6f)
                quadToRelative(0f, -1.94f, 0.93f, -3.027f)
                quadToRelative(0.93f, -1.088f, 2.569f, -1.088f)
                close()
                moveToRelative(4.846f, 7.998f)
                horizontalLineToRelative(-1.458f)
                quadToRelative(-0.28f, 0.884f, -1.133f, 1.378f)
                quadToRelative(-0.854f, 0.494f, -2.087f, 0.494f)
                quadToRelative(-1.68f, 0f, -2.676f, -1.114f)
                quadToRelative(-0.991f, -1.118f, -0.991f, -3.013f)
                verticalLineToRelative(-0.414f)
                horizontalLineTo(24f)
                verticalLineToRelative(-0.953f)
                quadToRelative(0f, -1.807f, -0.578f, -3.074f)
                quadToRelative(-0.574f, -1.267f, -1.67f, -1.933f)
                quadToRelative(-1.094f, -0.67f, -2.652f, -0.67f)
                quadToRelative(-1.493f, 0f, -2.615f, 0.658f)
                quadToRelative(-1.118f, 0.655f, -1.738f, 1.838f)
                quadToRelative(-0.617f, 1.183f, -0.617f, 2.775f)
                verticalLineToRelative(1.761f)
                quadToRelative(0f, 2.58f, 1.352f, 4.016f)
                quadToRelative(1.351f, 1.436f, 3.786f, 1.436f)
                quadToRelative(1.221f, 0f, 2.205f, -0.394f)
                quadToRelative(0.98f, -0.39f, 1.627f, -1.11f)
                quadToRelative(0.643f, -0.717f, 0.846f, -1.681f)
                close()
            }
        }.build()
        return _Remark!!
    }

@Suppress("ObjectPropertyName")
private var _Remark: ImageVector? = null
