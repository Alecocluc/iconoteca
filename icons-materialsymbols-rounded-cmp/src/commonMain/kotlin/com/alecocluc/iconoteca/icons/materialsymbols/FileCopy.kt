package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FileCopy: ImageVector
    get() {
        if (_FileCopy != null) {
            return _FileCopy!!
        }
        _FileCopy = ImageVector.Builder(
            name = "FileCopy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 800f)
                lineTo(260f, 800f)
                quadTo(236f, 800f, 218f, 782f)
                quadTo(200f, 764f, 200f, 740f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(583f, 40f)
                quadTo(595.44f, 40f, 606.72f, 45f)
                quadTo(618f, 50f, 626f, 58f)
                lineTo(822f, 254f)
                quadTo(830f, 262f, 835f, 273.28f)
                quadTo(840f, 284.56f, 840f, 297f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                close()
                moveTo(780f, 298f)
                lineTo(623f, 298f)
                quadTo(604.25f, 298f, 591.13f, 284.87f)
                quadTo(578f, 271.75f, 578f, 253f)
                lineTo(578f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 298f)
                close()
                moveTo(140f, 920f)
                quadTo(116f, 920f, 98f, 902f)
                quadTo(80f, 884f, 80f, 860f)
                lineTo(80f, 271f)
                quadTo(80f, 258.25f, 88.68f, 249.62f)
                quadTo(97.35f, 241f, 110.18f, 241f)
                quadTo(123f, 241f, 131.5f, 249.62f)
                quadTo(140f, 258.25f, 140f, 271f)
                lineTo(140f, 860f)
                lineTo(608f, 860f)
                quadTo(620.75f, 860f, 629.38f, 868.68f)
                quadTo(638f, 877.35f, 638f, 890.18f)
                quadTo(638f, 903f, 629.38f, 911.5f)
                quadTo(620.75f, 920f, 608f, 920f)
                lineTo(140f, 920f)
                close()
                moveTo(260f, 100f)
                lineTo(260f, 298f)
                lineTo(260f, 100f)
                lineTo(260f, 740f)
                lineTo(260f, 100f)
                close()
            }
        }.build()
        return _FileCopy!!
    }

@Suppress("ObjectPropertyName")
private var _FileCopy: ImageVector? = null
