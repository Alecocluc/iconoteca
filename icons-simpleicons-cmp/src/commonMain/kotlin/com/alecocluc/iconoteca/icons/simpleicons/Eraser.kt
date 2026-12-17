package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eraser: ImageVector
    get() {
        if (_Eraser != null) {
            return _Eraser!!
        }
        _Eraser = ImageVector.Builder(
            name = "Eraser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.186f, 7.328f)
                curveToRelative(-0.248f, 0f, -0.482f, 0.168f, -0.608f, 0.443f)
                lineToRelative(-3.476f, 7.51f)
                curveToRelative(-0.283f, 0.61f, 0.057f, 1.39f, 0.605f, 1.39f)
                horizontalLineToRelative(10.682f)
                verticalLineTo(7.329f)
                close()
                moveToRelative(8.425f, 0f)
                lineToRelative(-0.002f, 9.344f)
                horizontalLineToRelative(7.205f)
                curveToRelative(0.248f, 0f, 0.482f, -0.168f, 0.608f, -0.443f)
                lineToRelative(3.476f, -7.51f)
                curveToRelative(0.283f, -0.61f, -0.057f, -1.39f, -0.605f, -1.39f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
