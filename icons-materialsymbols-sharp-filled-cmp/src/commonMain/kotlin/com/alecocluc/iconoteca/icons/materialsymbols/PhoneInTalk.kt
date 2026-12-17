package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PhoneInTalk: ImageVector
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
                moveTo(777f, 473f)
                quadTo(772f, 351.67f, 687.71f, 267.45f)
                quadTo(603.42f, 183.22f, 482f, 178.22f)
                lineTo(482f, 118f)
                quadTo(555f, 120f, 618.5f, 148.5f)
                quadTo(682f, 177f, 730f, 225f)
                quadTo(778f, 273f, 806.5f, 336.5f)
                quadTo(835f, 400f, 837f, 473f)
                lineTo(777f, 473f)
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
            }
        }.build()
        return _PhoneInTalk!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneInTalk: ImageVector? = null
