package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 680f)
                quadTo(197f, 680f, 138.5f, 621.5f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 138.5f, 338.5f)
                quadTo(197f, 280f, 280f, 280f)
                lineTo(420f, 280f)
                quadTo(432.75f, 280f, 441.38f, 288.68f)
                quadTo(450f, 297.35f, 450f, 310.18f)
                quadTo(450f, 323f, 441.38f, 331.5f)
                quadTo(432.75f, 340f, 420f, 340f)
                lineTo(280f, 340f)
                quadTo(221.67f, 340f, 180.83f, 380.76f)
                quadTo(140f, 421.53f, 140f, 479.76f)
                quadTo(140f, 538f, 180.83f, 579f)
                quadTo(221.67f, 620f, 280f, 620f)
                lineTo(420f, 620f)
                quadTo(432.75f, 620f, 441.38f, 628.68f)
                quadTo(450f, 637.35f, 450f, 650.18f)
                quadTo(450f, 663f, 441.38f, 671.5f)
                quadTo(432.75f, 680f, 420f, 680f)
                lineTo(280f, 680f)
                close()
                moveTo(355f, 510f)
                quadTo(342.25f, 510f, 333.63f, 501.32f)
                quadTo(325f, 492.65f, 325f, 479.82f)
                quadTo(325f, 467f, 333.63f, 458.5f)
                quadTo(342.25f, 450f, 355f, 450f)
                lineTo(605f, 450f)
                quadTo(617.75f, 450f, 626.38f, 458.68f)
                quadTo(635f, 467.35f, 635f, 480.18f)
                quadTo(635f, 493f, 626.38f, 501.5f)
                quadTo(617.75f, 510f, 605f, 510f)
                lineTo(355f, 510f)
                close()
                moveTo(540f, 680f)
                quadTo(527.25f, 680f, 518.63f, 671.32f)
                quadTo(510f, 662.65f, 510f, 649.82f)
                quadTo(510f, 637f, 518.63f, 628.5f)
                quadTo(527.25f, 620f, 540f, 620f)
                lineTo(680f, 620f)
                quadTo(738.33f, 620f, 779.17f, 579.24f)
                quadTo(820f, 538.47f, 820f, 480.24f)
                quadTo(820f, 422f, 779.17f, 381f)
                quadTo(738.33f, 340f, 680f, 340f)
                lineTo(540f, 340f)
                quadTo(527.25f, 340f, 518.63f, 331.32f)
                quadTo(510f, 322.65f, 510f, 309.82f)
                quadTo(510f, 297f, 518.63f, 288.5f)
                quadTo(527.25f, 280f, 540f, 280f)
                lineTo(680f, 280f)
                quadTo(763f, 280f, 821.5f, 338.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 821.5f, 621.5f)
                quadTo(763f, 680f, 680f, 680f)
                lineTo(540f, 680f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
