package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DisabledVisible: ImageVector
    get() {
        if (_DisabledVisible != null) {
            return _DisabledVisible!!
        }
        _DisabledVisible = ImageVector.Builder(
            name = "DisabledVisible",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                quadTo(880f, 488f, 879.5f, 496f)
                quadTo(879f, 504f, 878f, 512f)
                quadTo(865f, 504f, 849.5f, 495f)
                quadTo(834f, 486f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(414f, 140f, 357f, 161.5f)
                quadTo(300f, 183f, 258f, 220f)
                lineTo(531f, 493f)
                quadTo(518f, 499f, 506f, 506f)
                quadTo(494f, 513f, 482f, 521f)
                lineTo(219f, 258f)
                quadTo(182f, 301f, 161f, 358f)
                quadTo(140f, 415f, 140f, 480f)
                quadTo(140f, 605f, 214.5f, 696.5f)
                quadTo(289f, 788f, 406f, 812f)
                quadTo(421f, 829f, 441f, 848f)
                quadTo(461f, 867f, 480f, 880f)
                close()
                moveTo(801f, 787.5f)
                quadTo(858f, 755f, 894f, 700f)
                quadTo(858f, 645f, 801f, 612.5f)
                quadTo(744f, 580f, 680f, 580f)
                quadTo(616f, 580f, 559f, 612.5f)
                quadTo(502f, 645f, 466f, 700f)
                quadTo(502f, 755f, 559f, 787.5f)
                quadTo(616f, 820f, 680f, 820f)
                quadTo(744f, 820f, 801f, 787.5f)
                close()
                moveTo(508.5f, 829.5f)
                quadTo(433f, 779f, 400f, 700f)
                quadTo(433f, 621f, 508.5f, 570.5f)
                quadTo(584f, 520f, 680f, 520f)
                quadTo(776f, 520f, 851.5f, 570.5f)
                quadTo(927f, 621f, 960f, 700f)
                quadTo(927f, 779f, 851.5f, 829.5f)
                quadTo(776f, 880f, 680f, 880f)
                quadTo(584f, 880f, 508.5f, 829.5f)
                close()
                moveTo(680f, 760f)
                quadTo(655f, 760f, 637.5f, 742.5f)
                quadTo(620f, 725f, 620f, 700f)
                quadTo(620f, 675f, 637.5f, 657.5f)
                quadTo(655f, 640f, 680f, 640f)
                quadTo(705f, 640f, 722.5f, 657.5f)
                quadTo(740f, 675f, 740f, 700f)
                quadTo(740f, 725f, 722.5f, 742.5f)
                quadTo(705f, 760f, 680f, 760f)
                close()
            }
        }.build()
        return _DisabledVisible!!
    }

@Suppress("ObjectPropertyName")
private var _DisabledVisible: ImageVector? = null
