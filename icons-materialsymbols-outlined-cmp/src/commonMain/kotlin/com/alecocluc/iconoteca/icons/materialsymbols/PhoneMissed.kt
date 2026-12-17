package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PhoneMissed: ImageVector
    get() {
        if (_PhoneMissed != null) {
            return _PhoneMissed!!
        }
        _PhoneMissed = ImageVector.Builder(
            name = "PhoneMissed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 814f)
                lineTo(42f, 720f)
                quadTo(33f, 711f, 33.5f, 699f)
                quadTo(34f, 687f, 42f, 677f)
                quadTo(124f, 581f, 239f, 530.5f)
                quadTo(354f, 480f, 480f, 480f)
                quadTo(606f, 480f, 721f, 530.5f)
                quadTo(836f, 581f, 918f, 677f)
                quadTo(926f, 687f, 926.5f, 699f)
                quadTo(927f, 711f, 918f, 720f)
                lineTo(824f, 814f)
                quadTo(816f, 822f, 801f, 823f)
                quadTo(786f, 824f, 777f, 817f)
                lineTo(663f, 732f)
                quadTo(657f, 727.5f, 654f, 721.5f)
                quadTo(651f, 715.5f, 651f, 708f)
                lineTo(651f, 569f)
                quadTo(609f, 553f, 565.5f, 546.5f)
                quadTo(522f, 540f, 480f, 540f)
                quadTo(438f, 540f, 394.5f, 546.5f)
                quadTo(351f, 553f, 309f, 569f)
                lineTo(309f, 708f)
                quadTo(309f, 715.5f, 306f, 721.5f)
                quadTo(303f, 727.5f, 297f, 732f)
                lineTo(182.81f, 817.28f)
                quadTo(171f, 826f, 158.31f, 825.08f)
                quadTo(145.63f, 824.15f, 136f, 814f)
                close()
                moveTo(244f, 590f)
                quadTo(206f, 609f, 171f, 635.5f)
                quadTo(136f, 662f, 104f, 692f)
                lineTo(161f, 751f)
                lineTo(244f, 690f)
                lineTo(244f, 590f)
                close()
                moveTo(711f, 586f)
                lineTo(711f, 684f)
                lineTo(798f, 750f)
                lineTo(856f, 692f)
                quadTo(824f, 659f, 787.5f, 633.5f)
                quadTo(751f, 608f, 711f, 586f)
                close()
                moveTo(244f, 590f)
                close()
                moveTo(711f, 586f)
                close()
                moveTo(479f, 437f)
                lineTo(268f, 223f)
                lineTo(268f, 345f)
                lineTo(208f, 345f)
                lineTo(208f, 120f)
                lineTo(433f, 120f)
                lineTo(433f, 180f)
                lineTo(307f, 180f)
                lineTo(480f, 351f)
                lineTo(711f, 119f)
                lineTo(754f, 162f)
                lineTo(479f, 437f)
                close()
            }
        }.build()
        return _PhoneMissed!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneMissed: ImageVector? = null
