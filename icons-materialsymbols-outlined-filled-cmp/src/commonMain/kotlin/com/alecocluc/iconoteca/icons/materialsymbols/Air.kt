package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Air: ImageVector
    get() {
        if (_Air != null) {
            return _Air!!
        }
        _Air = ImageVector.Builder(
            name = "Air",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465f, 800f)
                quadTo(411f, 800f, 379.5f, 772f)
                quadTo(348f, 744f, 348f, 687f)
                lineTo(416f, 687f)
                quadTo(416f, 713f, 427.5f, 726.5f)
                quadTo(439f, 740f, 465f, 740f)
                quadTo(492f, 740f, 503.5f, 728f)
                quadTo(515f, 716f, 515f, 687f)
                quadTo(515f, 658f, 503.5f, 644.5f)
                quadTo(492f, 631f, 465f, 631f)
                lineTo(80f, 631f)
                lineTo(80f, 571f)
                lineTo(465f, 571f)
                quadTo(519f, 571f, 547f, 599f)
                quadTo(575f, 627f, 575f, 687f)
                quadTo(575f, 744f, 547f, 772f)
                quadTo(519f, 800f, 465f, 800f)
                close()
                moveTo(80f, 392f)
                lineTo(80f, 332f)
                lineTo(628f, 332f)
                quadTo(665f, 332f, 682f, 314.5f)
                quadTo(699f, 297f, 699f, 256f)
                quadTo(699f, 215f, 682f, 197.5f)
                quadTo(665f, 180f, 628f, 180f)
                quadTo(590f, 180f, 573f, 200.5f)
                quadTo(556f, 221f, 556f, 252f)
                lineTo(496f, 252f)
                quadTo(496f, 194f, 531f, 157f)
                quadTo(566f, 120f, 628f, 120f)
                quadTo(689f, 120f, 724f, 155.5f)
                quadTo(759f, 191f, 759f, 256f)
                quadTo(759f, 321f, 724f, 356.5f)
                quadTo(689f, 392f, 628f, 392f)
                lineTo(80f, 392f)
                close()
                moveTo(752f, 722f)
                lineTo(752f, 662f)
                quadTo(787f, 662f, 803.5f, 642.5f)
                quadTo(820f, 623f, 820f, 586f)
                quadTo(820f, 548f, 801.5f, 531f)
                quadTo(783f, 514f, 748f, 514f)
                lineTo(80f, 514f)
                lineTo(80f, 454f)
                lineTo(748f, 454f)
                quadTo(810f, 454f, 845f, 489f)
                quadTo(880f, 524f, 880f, 586f)
                quadTo(880f, 650f, 847f, 686f)
                quadTo(814f, 722f, 752f, 722f)
                close()
            }
        }.build()
        return _Air!!
    }

@Suppress("ObjectPropertyName")
private var _Air: ImageVector? = null
