package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ContactsProduct: ImageVector
    get() {
        if (_ContactsProduct != null) {
            return _ContactsProduct!!
        }
        _ContactsProduct = ImageVector.Builder(
            name = "ContactsProduct",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185f, 880f)
                quadTo(169f, 880f, 156f, 867f)
                quadTo(143f, 854f, 143f, 838f)
                lineTo(143f, 733f)
                quadTo(143f, 643f, 199f, 574f)
                quadTo(255f, 505f, 343f, 486f)
                quadTo(303f, 514f, 281f, 556.5f)
                quadTo(259f, 599f, 259f, 648f)
                lineTo(259f, 838f)
                quadTo(259f, 849f, 262f, 860f)
                quadTo(265f, 871f, 272f, 880f)
                lineTo(185f, 880f)
                close()
                moveTo(332f, 880f)
                quadTo(315f, 880f, 302.5f, 867.5f)
                quadTo(290f, 855f, 290f, 838f)
                lineTo(290f, 648f)
                quadTo(290f, 578f, 339.5f, 529f)
                quadTo(389f, 480f, 459f, 480f)
                lineTo(648f, 480f)
                quadTo(718f, 480f, 767f, 529f)
                quadTo(816f, 578f, 816f, 648f)
                lineTo(816f, 712f)
                quadTo(816f, 782f, 767f, 831f)
                quadTo(718f, 880f, 648f, 880f)
                lineTo(332f, 880f)
                close()
                moveTo(480f, 396f)
                quadTo(414f, 396f, 368f, 350f)
                quadTo(322f, 304f, 322f, 238f)
                quadTo(322f, 172f, 368f, 126f)
                quadTo(414f, 80f, 480f, 80f)
                quadTo(546f, 80f, 592f, 126f)
                quadTo(638f, 172f, 638f, 238f)
                quadTo(638f, 304f, 592f, 350f)
                quadTo(546f, 396f, 480f, 396f)
                close()
            }
        }.build()
        return _ContactsProduct!!
    }

@Suppress("ObjectPropertyName")
private var _ContactsProduct: ImageVector? = null
