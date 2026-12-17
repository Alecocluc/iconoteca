package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Babelio: ImageVector
    get() {
        if (_Babelio != null) {
            return _Babelio!!
        }
        _Babelio = ImageVector.Builder(
            name = "Babelio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.283f, 0f)
                arcToRelative(13.994f, 13.994f, 0f, false, true, -6.566f, 7.588f)
                verticalLineToRelative(4.691f)
                arcToRelative(20.538f, 20.538f, 0f, false, false, 6.566f, -3.676f)
                close()
                moveToRelative(3.283f, 7.7f)
                arcToRelative(22.121f, 22.121f, 0f, false, true, -13.132f, 7.03f)
                verticalLineToRelative(4.213f)
                arcToRelative(35.545f, 35.545f, 0f, false, false, 3.836f, -0.564f)
                arcToRelative(35.118f, 35.118f, 0f, false, false, 9.296f, -3.322f)
                close()
                moveToRelative(3.282f, 7.331f)
                arcToRelative(36.747f, 36.747f, 0f, false, true, -19.696f, 5.686f)
                verticalLineTo(24f)
                horizontalLineToRelative(19.696f)
                close()
            }
        }.build()
        return _Babelio!!
    }

@Suppress("ObjectPropertyName")
private var _Babelio: ImageVector? = null
