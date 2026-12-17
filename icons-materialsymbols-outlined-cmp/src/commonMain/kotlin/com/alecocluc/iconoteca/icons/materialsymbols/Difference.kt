package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Difference: ImageVector
    get() {
        if (_Difference != null) {
            return _Difference!!
        }
        _Difference = ImageVector.Builder(
            name = "Difference",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 434f)
                lineTo(550f, 434f)
                lineTo(550f, 350f)
                lineTo(634f, 350f)
                lineTo(634f, 290f)
                lineTo(550f, 290f)
                lineTo(550f, 206f)
                lineTo(490f, 206f)
                lineTo(490f, 290f)
                lineTo(406f, 290f)
                lineTo(406f, 350f)
                lineTo(490f, 350f)
                lineTo(490f, 434f)
                close()
                moveTo(406f, 590f)
                lineTo(634f, 590f)
                lineTo(634f, 530f)
                lineTo(406f, 530f)
                lineTo(406f, 590f)
                close()
                moveTo(260f, 800f)
                quadTo(236f, 800f, 218f, 782f)
                quadTo(200f, 764f, 200f, 740f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(608f, 40f)
                lineTo(840f, 272f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(260f, 800f)
                close()
                moveTo(260f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 298f)
                lineTo(578f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 740f)
                close()
                moveTo(140f, 920f)
                quadTo(116f, 920f, 98f, 902f)
                quadTo(80f, 884f, 80f, 860f)
                lineTo(80f, 241f)
                lineTo(140f, 241f)
                lineTo(140f, 860f)
                lineTo(638f, 860f)
                lineTo(638f, 920f)
                lineTo(140f, 920f)
                close()
                moveTo(260f, 740f)
                lineTo(260f, 100f)
                lineTo(260f, 740f)
                close()
            }
        }.build()
        return _Difference!!
    }

@Suppress("ObjectPropertyName")
private var _Difference: ImageVector? = null
