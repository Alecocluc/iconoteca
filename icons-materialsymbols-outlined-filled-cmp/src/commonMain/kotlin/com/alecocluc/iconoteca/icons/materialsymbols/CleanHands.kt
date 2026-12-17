package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CleanHands: ImageVector
    get() {
        if (_CleanHands != null) {
            return _CleanHands!!
        }
        _CleanHands = ImageVector.Builder(
            name = "CleanHands",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255f, 823f)
                lineTo(255f, 486f)
                lineTo(338f, 486f)
                quadTo(343f, 486f, 348.5f, 487f)
                quadTo(354f, 488f, 359f, 490f)
                lineTo(604f, 582f)
                quadTo(630f, 592f, 648f, 613f)
                quadTo(666f, 634f, 666f, 661f)
                quadTo(666f, 669f, 661f, 674f)
                quadTo(656f, 679f, 648f, 679f)
                lineTo(575f, 679f)
                quadTo(552f, 679f, 529.5f, 675.5f)
                quadTo(507f, 672f, 485f, 665f)
                lineTo(412f, 641f)
                lineTo(402f, 669f)
                lineTo(477f, 695f)
                quadTo(503f, 704f, 531f, 706.5f)
                quadTo(559f, 709f, 587f, 709f)
                lineTo(782f, 709f)
                quadTo(824f, 709f, 852f, 740.5f)
                quadTo(880f, 772f, 880f, 816f)
                lineTo(567f, 912f)
                lineTo(255f, 823f)
                close()
                moveTo(40f, 880f)
                lineTo(40f, 486f)
                lineTo(194f, 486f)
                lineTo(194f, 880f)
                lineTo(40f, 880f)
                close()
                moveTo(590f, 513f)
                lineTo(360f, 426f)
                lineTo(209f, 426f)
                quadTo(213f, 358f, 258f, 308f)
                quadTo(303f, 258f, 370f, 242f)
                lineTo(370f, 140f)
                lineTo(310f, 140f)
                lineTo(310f, 80f)
                lineTo(520f, 80f)
                quadTo(548f, 80f, 574.5f, 88f)
                quadTo(601f, 96f, 624f, 112f)
                lineTo(580f, 156f)
                quadTo(566f, 148f, 551f, 144f)
                quadTo(536f, 140f, 520f, 140f)
                lineTo(430f, 140f)
                lineTo(430f, 242f)
                quadTo(499f, 256f, 544.5f, 308.5f)
                quadTo(590f, 361f, 590f, 430f)
                lineTo(590f, 513f)
                close()
                moveTo(717f, 355f)
                quadTo(696f, 334f, 696f, 304f)
                quadTo(696f, 262f, 720f, 228f)
                lineTo(768f, 160f)
                lineTo(816f, 228f)
                quadTo(840f, 262f, 840f, 304f)
                quadTo(840f, 334f, 819f, 355f)
                quadTo(798f, 376f, 768f, 376f)
                quadTo(738f, 376f, 717f, 355f)
                close()
            }
        }.build()
        return _CleanHands!!
    }

@Suppress("ObjectPropertyName")
private var _CleanHands: ImageVector? = null
