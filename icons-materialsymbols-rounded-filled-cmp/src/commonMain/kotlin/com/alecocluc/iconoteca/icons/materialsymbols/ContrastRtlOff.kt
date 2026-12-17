package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContrastRtlOff: ImageVector
    get() {
        if (_ContrastRtlOff != null) {
            return _ContrastRtlOff!!
        }
        _ContrastRtlOff = ImageVector.Builder(
            name = "ContrastRtlOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(812f, 897f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38.5f, 111.5f)
                quadTo(39f, 99f, 48f, 90f)
                quadTo(57f, 81f, 69.5f, 81f)
                quadTo(82f, 81f, 91f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 855f, 897f)
                quadTo(846f, 906f, 833.5f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                close()
                moveTo(480f, 820f)
                quadTo(535f, 820f, 584f, 804.5f)
                quadTo(633f, 789f, 675f, 761f)
                lineTo(480f, 566f)
                lineTo(480f, 820f)
                close()
                moveTo(880f, 480f)
                quadTo(880f, 539f, 865.5f, 590.5f)
                quadTo(851f, 642f, 827f, 684f)
                quadTo(821f, 695f, 809f, 697f)
                quadTo(797f, 699f, 786f, 692f)
                quadTo(775f, 685f, 772.5f, 673f)
                quadTo(770f, 661f, 776f, 650f)
                quadTo(797f, 612f, 808.5f, 569.5f)
                quadTo(820f, 527f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                lineTo(480f, 358f)
                quadTo(480f, 368f, 470.5f, 371.5f)
                quadTo(461f, 375f, 454f, 368f)
                lineTo(277f, 191f)
                quadTo(263f, 177f, 265f, 158f)
                quadTo(267f, 139f, 284f, 129f)
                quadTo(328f, 105f, 377f, 92.5f)
                quadTo(426f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                close()
            }
        }.build()
        return _ContrastRtlOff!!
    }

@Suppress("ObjectPropertyName")
private var _ContrastRtlOff: ImageVector? = null
