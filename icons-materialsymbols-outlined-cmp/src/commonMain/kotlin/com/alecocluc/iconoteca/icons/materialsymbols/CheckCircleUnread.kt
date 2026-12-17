package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CheckCircleUnread: ImageVector
    get() {
        if (_CheckCircleUnread != null) {
            return _CheckCircleUnread!!
        }
        _CheckCircleUnread = ImageVector.Builder(
            name = "CheckCircleUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(692f, 267.88f)
                quadTo(660f, 235.76f, 660f, 189.88f)
                quadTo(660f, 144f, 692.12f, 112f)
                quadTo(724.24f, 80f, 770.12f, 80f)
                quadTo(816f, 80f, 848f, 112.12f)
                quadTo(880f, 144.24f, 880f, 190.12f)
                quadTo(880f, 236f, 847.88f, 268f)
                quadTo(815.76f, 300f, 769.88f, 300f)
                quadTo(724f, 300f, 692f, 267.88f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(512f, 80f, 542.52f, 85f)
                quadTo(573.04f, 90f, 603f, 100f)
                quadTo(595.14f, 112.53f, 590.14f, 126.89f)
                quadTo(585.14f, 141.26f, 583f, 156f)
                quadTo(557.88f, 148f, 532.13f, 144f)
                quadTo(506.38f, 140f, 480f, 140f)
                quadTo(337.63f, 140f, 238.81f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 453.62f, 816f, 427.87f)
                quadTo(812f, 402.12f, 804f, 377f)
                quadTo(818.74f, 374.86f, 833.11f, 369.86f)
                quadTo(847.47f, 364.86f, 860f, 357f)
                quadTo(870f, 386.96f, 875f, 417.48f)
                quadTo(880f, 448f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(421f, 662f)
                lineTo(711f, 372f)
                quadTo(694f, 367f, 680f, 359f)
                quadTo(666f, 351f, 652f, 340f)
                lineTo(421f, 571f)
                lineTo(301f, 451f)
                lineTo(256f, 496f)
                lineTo(421f, 662f)
                close()
            }
        }.build()
        return _CheckCircleUnread!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircleUnread: ImageVector? = null
