package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Shop: ImageVector
    get() {
        if (_Shop != null) {
            return _Shop!!
        }
        _Shop = ImageVector.Builder(
            name = "Shop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 685f)
                lineTo(612f, 566f)
                quadTo(626f, 557.21f, 626f, 541.11f)
                quadTo(626f, 525f, 612f, 516f)
                lineTo(431f, 396f)
                quadTo(416f, 386f, 400f, 394.37f)
                quadTo(384f, 402.74f, 384f, 421f)
                lineTo(384f, 660f)
                quadTo(384f, 678.26f, 399.5f, 686.63f)
                quadTo(415f, 695f, 430f, 685f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 270f)
                quadTo(80f, 257.25f, 88.63f, 248.62f)
                quadTo(97.25f, 240f, 110f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 116f, 338f, 98f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98f)
                quadTo(640f, 116f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(850f, 240f)
                quadTo(862.75f, 240f, 871.38f, 248.62f)
                quadTo(880f, 257.25f, 880f, 270f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(140f, 780f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _Shop!!
    }

@Suppress("ObjectPropertyName")
private var _Shop: ImageVector? = null
