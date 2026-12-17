package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Charger: ImageVector
    get() {
        if (_Charger != null) {
            return _Charger!!
        }
        _Charger = ImageVector.Builder(
            name = "Charger",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(476f, 748f)
                lineTo(622f, 439f)
                quadTo(626f, 431f, 621f, 424.5f)
                quadTo(616f, 418f, 608f, 418f)
                lineTo(502f, 418f)
                lineTo(502f, 211f)
                quadTo(502f, 205f, 496f, 204f)
                quadTo(490f, 203f, 488f, 208f)
                lineTo(342f, 517f)
                quadTo(338f, 525f, 343f, 531.5f)
                quadTo(348f, 538f, 356f, 538f)
                lineTo(462f, 538f)
                lineTo(462f, 745f)
                quadTo(462f, 751f, 468f, 752f)
                quadTo(474f, 753f, 476f, 748f)
                close()
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 565f, 849f, 638f)
                quadTo(818f, 711f, 764f, 765f)
                quadTo(710f, 819f, 637f, 849.5f)
                quadTo(564f, 880f, 480f, 880f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                close()
            }
        }.build()
        return _Charger!!
    }

@Suppress("ObjectPropertyName")
private var _Charger: ImageVector? = null
