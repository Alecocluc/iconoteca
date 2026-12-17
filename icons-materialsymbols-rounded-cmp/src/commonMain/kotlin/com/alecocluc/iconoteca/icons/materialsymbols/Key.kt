package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 528f)
                quadTo(212f, 508f, 212f, 480f)
                quadTo(212f, 452f, 232f, 432f)
                quadTo(252f, 412f, 280f, 412f)
                quadTo(308f, 412f, 328f, 432f)
                quadTo(348f, 452f, 348f, 480f)
                quadTo(348f, 508f, 328f, 528f)
                quadTo(308f, 548f, 280f, 548f)
                quadTo(252f, 548f, 232f, 528f)
                close()
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                quadTo(352f, 240f, 406f, 274f)
                quadTo(460f, 308f, 491f, 377f)
                lineTo(835f, 377f)
                quadTo(841f, 377f, 846f, 379f)
                quadTo(851f, 381f, 856f, 386f)
                lineTo(938f, 468f)
                quadTo(943f, 473f, 945f, 478.5f)
                quadTo(947f, 484f, 947f, 490f)
                quadTo(947f, 496f, 944.5f, 501f)
                quadTo(942f, 506f, 937f, 511f)
                lineTo(812f, 626f)
                quadTo(808f, 630f, 803f, 632f)
                quadTo(798f, 634f, 793f, 634f)
                quadTo(788f, 634f, 783.5f, 633f)
                quadTo(779f, 632f, 774f, 629f)
                lineTo(705f, 579f)
                lineTo(635f, 630f)
                quadTo(631f, 633f, 626.5f, 634f)
                quadTo(622f, 635f, 617f, 635f)
                quadTo(612f, 635f, 607.5f, 633.5f)
                quadTo(603f, 632f, 599f, 629f)
                lineTo(542f, 583f)
                lineTo(491f, 583f)
                quadTo(466f, 643f, 412.5f, 681.5f)
                quadTo(359f, 720f, 280f, 720f)
                close()
                moveTo(280f, 660f)
                quadTo(338f, 660f, 387f, 621.5f)
                quadTo(436f, 583f, 450f, 523f)
                lineTo(564f, 523f)
                lineTo(618f, 568f)
                quadTo(617f, 568f, 618f, 568f)
                lineTo(618.5f, 568f)
                lineTo(618f, 568f)
                lineTo(706f, 505f)
                lineTo(788f, 567f)
                lineTo(787.5f, 567f)
                lineTo(788f, 567f)
                lineTo(873f, 488f)
                lineTo(873.5f, 488.5f)
                lineTo(873f, 488f)
                lineTo(873.5f, 488f)
                lineTo(873f, 488f)
                lineTo(822f, 437f)
                lineTo(450f, 437f)
                quadTo(438f, 381f, 390f, 340.5f)
                quadTo(342f, 300f, 280f, 300f)
                quadTo(205f, 300f, 152.5f, 352.5f)
                quadTo(100f, 405f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
