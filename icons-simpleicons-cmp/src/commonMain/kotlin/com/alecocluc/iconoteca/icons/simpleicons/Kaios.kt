package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kaios: ImageVector
    get() {
        if (_Kaios != null) {
            return _Kaios!!
        }
        _Kaios = ImageVector.Builder(
            name = "Kaios",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.3419f, 0.0001f)
                arcToRelative(3.6735f, 3.6735f, 0f, false, false, -3.647f, 3.6735f)
                arcToRelative(3.6727f, 3.6727f, 0f, false, false, 3.6735f, 3.6734f)
                arcToRelative(3.6735f, 3.6735f, 0f, true, false, -0.0265f, -7.3469f)
                close()
                moveTo(4.6233f, 0.16f)
                arcToRelative(2.7459f, 2.7459f, 0f, false, false, -2.7475f, 2.7473f)
                verticalLineToRelative(18.167f)
                arcToRelative(2.7474f, 2.7474f, 0f, true, false, 5.4942f, 0f)
                verticalLineTo(2.9071f)
                arcTo(2.749f, 2.749f, 0f, false, false, 4.6233f, 0.16f)
                close()
                moveToRelative(6.9494f, 7.2078f)
                arcToRelative(2.729f, 2.729f, 0f, false, false, -2.237f, 4.2947f)
                lineToRelative(7.8107f, 11.1541f)
                arcToRelative(2.729f, 2.729f, 0f, true, false, 4.4706f, -3.1307f)
                lineTo(13.8062f, 8.5311f)
                arcToRelative(2.729f, 2.729f, 0f, false, false, -2.2335f, -1.1634f)
                close()
            }
        }.build()
        return _Kaios!!
    }

@Suppress("ObjectPropertyName")
private var _Kaios: ImageVector? = null
