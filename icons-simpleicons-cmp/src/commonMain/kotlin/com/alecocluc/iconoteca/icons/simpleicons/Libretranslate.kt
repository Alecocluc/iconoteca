package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libretranslate: ImageVector
    get() {
        if (_Libretranslate != null) {
            return _Libretranslate!!
        }
        _Libretranslate = ImageVector.Builder(
            name = "Libretranslate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.7835f, 0f)
                quadToRelative(-1.7162f, 4.666f, -8.892f, 7.991f)
                lineToRelative(1.3623f, 1.523f)
                quadToRelative(5.3951f, -2.6385f, 7.8192f, -5.996f)
                quadToRelative(2.4777f, 3.1857f, 8.1948f, 6.1247f)
                lineTo(23.544f, 8.066f)
                quadToRelative(-6.103f, -2.9283f, -8.4198f, -6.2425f)
                quadToRelative(0.118f, -0.1824f, 0.4827f, -1.255f)
                close()
                moveTo(9.5467f, 7.991f)
                quadToRelative(-0.3218f, 3.5075f, -1.4481f, 5.8028f)
                quadToRelative(-1.1155f, 2.2953f, -3.6683f, 4.5692f)
                lineToRelative(1.4265f, 1.2763f)
                quadToRelative(2.8426f, -2.6064f, 4.1941f, -5.556f)
                quadToRelative(1.1799f, 1.0297f, 2.4133f, 2.6494f)
                lineToRelative(1.4588f, -1.3086f)
                quadToRelative(-1.1477f, -1.4587f, -3.2286f, -3.25f)
                quadToRelative(0.547f, -2.0271f, 0.7614f, -3.9793f)
                close()
                moveToRelative(7.1007f, 0f)
                quadToRelative(-0.1716f, 4.151f, -1.4158f, 6.3927f)
                quadToRelative(-1.2444f, 2.2417f, -3.7328f, 3.8934f)
                lineToRelative(1.4051f, 1.298f)
                quadToRelative(3.5718f, -2.6065f, 4.7088f, -5.8242f)
                quadToRelative(1.7268f, 3.4644f, 4.8696f, 5.867f)
                lineToRelative(1.4051f, -1.3408f)
                quadToRelative(-1.7806f, -1.3192f, -3.0141f, -2.7887f)
                quadToRelative(-1.2227f, -1.4801f, -1.8662f, -3.0461f)
                quadToRelative(-0.6328f, -1.5767f, -0.6328f, -2.1452f)
                lineToRelative(0.075f, -0.751f)
                quadToRelative(0.0859f, -0.8366f, 0.0859f, -1.3942f)
                close()
                moveTo(0.1126f, 8.8018f)
                verticalLineTo(24f)
                horizontalLineToRelative(9.4443f)
                verticalLineToRelative(-1.7095f)
                horizontalLineTo(2.0515f)
                verticalLineTo(8.8018f)
                close()
            }
        }.build()
        return _Libretranslate!!
    }

@Suppress("ObjectPropertyName")
private var _Libretranslate: ImageVector? = null
