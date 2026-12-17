package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Favro: ImageVector
    get() {
        if (_Favro != null) {
            return _Favro!!
        }
        _Favro = ImageVector.Builder(
            name = "Favro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.586f, 1.655f)
                arcToRelative(6.623f, 6.623f, 0f, false, false, -6.62f, 6.62f)
                verticalLineToRelative(0.773f)
                arcToRelative(7.503f, 7.503f, 0f, false, true, 3.31f, 3.269f)
                verticalLineTo(8.276f)
                arcToRelative(3.302f, 3.302f, 0f, false, true, 3.31f, -3.31f)
                arcTo(1.66f, 1.66f, 0f, false, false, 13.24f, 3.31f)
                arcToRelative(1.66f, 1.66f, 0f, false, false, -1.656f, -1.655f)
                close()
                moveToRelative(-9.93f, 7.448f)
                arcTo(1.66f, 1.66f, 0f, false, false, 0f, 10.758f)
                curveToRelative(0f, 0.91f, 0.745f, 1.655f, 1.655f, 1.655f)
                arcToRelative(3.302f, 3.302f, 0f, false, true, 3.31f, 3.31f)
                verticalLineToRelative(4.966f)
                curveToRelative(0f, 0.91f, 0.745f, 1.655f, 1.655f, 1.655f)
                arcToRelative(1.66f, 1.66f, 0f, false, false, 1.655f, -1.655f)
                verticalLineToRelative(-4.966f)
                arcToRelative(6.623f, 6.623f, 0f, false, false, -6.62f, -6.621f)
                close()
                moveToRelative(15.724f, 0f)
                arcToRelative(6.623f, 6.623f, 0f, false, false, -6.622f, 6.621f)
                arcToRelative(6.623f, 6.623f, 0f, false, false, 6.622f, 6.621f)
                arcToRelative(6.583f, 6.583f, 0f, false, false, 3.462f, -0.979f)
                curveToRelative(0.262f, 0.58f, 0.84f, 0.98f, 1.503f, 0.98f)
                arcTo(1.66f, 1.66f, 0f, false, false, 24f, 20.69f)
                verticalLineToRelative(-9.93f)
                arcToRelative(1.66f, 1.66f, 0f, false, false, -1.655f, -1.655f)
                curveToRelative(-0.676f, 0f, -1.241f, 0.4f, -1.503f, 0.979f)
                arcToRelative(6.574f, 6.574f, 0f, false, false, -3.462f, -0.98f)
                close()
                moveToRelative(0f, 3.311f)
                arcToRelative(3.303f, 3.303f, 0f, false, true, 3.31f, 3.31f)
                arcToRelative(3.303f, 3.303f, 0f, false, true, -3.31f, 3.31f)
                arcToRelative(3.302f, 3.302f, 0f, false, true, -3.31f, -3.31f)
                arcToRelative(3.303f, 3.303f, 0f, false, true, 3.31f, -3.31f)
                close()
            }
        }.build()
        return _Favro!!
    }

@Suppress("ObjectPropertyName")
private var _Favro: ImageVector? = null
