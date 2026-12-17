package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PhoneInTalk: ImageVector
    get() {
        if (_PhoneInTalk != null) {
            return _PhoneInTalk!!
        }
        _PhoneInTalk = ImageVector.Builder(
            name = "PhoneInTalk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(776f, 473f)
                quadTo(771f, 352f, 687f, 268f)
                quadTo(603f, 184f, 482f, 179f)
                lineTo(482f, 119f)
                quadTo(554f, 121f, 617.5f, 149.5f)
                quadTo(681f, 178f, 729f, 226f)
                quadTo(777f, 274f, 805.5f, 337.5f)
                quadTo(834f, 401f, 836f, 473f)
                lineTo(776f, 473f)
                close()
                moveTo(607f, 473f)
                quadTo(602f, 423f, 567f, 388.5f)
                quadTo(532f, 354f, 482f, 349f)
                lineTo(482f, 289f)
                quadTo(557f, 294f, 609.5f, 346f)
                quadTo(662f, 398f, 667f, 473f)
                lineTo(607f, 473f)
                close()
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 336f, 625f)
                quadTo(233f, 523f, 176.5f, 406f)
                quadTo(120f, 289f, 120f, 180f)
                lineTo(120f, 120f)
                lineTo(335f, 120f)
                lineTo(375f, 309f)
                lineTo(258f, 428f)
                quadTo(286f, 473f, 315.5f, 511.5f)
                quadTo(345f, 550f, 377f, 582f)
                quadTo(413f, 618f, 454f, 649.5f)
                quadTo(495f, 681f, 542f, 707f)
                lineTo(659f, 586f)
                lineTo(840f, 625f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(229f, 372f)
                lineTo(310f, 290f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                quadTo(180f, 218f, 191.5f, 265f)
                quadTo(203f, 312f, 229f, 372f)
                close()
                moveTo(598f, 735f)
                quadTo(639f, 754f, 687f, 766f)
                quadTo(735f, 778f, 780f, 780f)
                lineTo(780f, 673f)
                lineTo(677f, 652f)
                lineTo(598f, 735f)
                close()
                moveTo(229f, 372f)
                close()
                moveTo(598f, 735f)
                close()
            }
        }.build()
        return _PhoneInTalk!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneInTalk: ImageVector? = null
