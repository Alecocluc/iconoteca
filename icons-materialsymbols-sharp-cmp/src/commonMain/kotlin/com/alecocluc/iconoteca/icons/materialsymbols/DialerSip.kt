package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DialerSip: ImageVector
    get() {
        if (_DialerSip != null) {
            return _DialerSip!!
        }
        _DialerSip = ImageVector.Builder(
            name = "DialerSip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 335.5f, 625f)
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
                moveTo(467f, 325f)
                lineTo(467f, 292f)
                lineTo(553f, 292f)
                lineTo(553f, 239f)
                lineTo(467f, 239f)
                lineTo(467f, 120f)
                lineTo(586f, 120f)
                lineTo(586f, 153f)
                lineTo(500f, 153f)
                lineTo(500f, 206f)
                lineTo(586f, 206f)
                lineTo(586f, 325f)
                lineTo(467f, 325f)
                close()
                moveTo(638f, 325f)
                lineTo(638f, 120f)
                lineTo(671f, 120f)
                lineTo(671f, 325f)
                lineTo(638f, 325f)
                close()
                moveTo(723f, 325f)
                lineTo(723f, 120f)
                lineTo(842f, 120f)
                lineTo(842f, 239f)
                lineTo(756f, 239f)
                lineTo(756f, 325f)
                lineTo(723f, 325f)
                close()
                moveTo(756f, 206f)
                lineTo(809f, 206f)
                lineTo(809f, 153f)
                lineTo(756f, 153f)
                lineTo(756f, 206f)
                close()
            }
        }.build()
        return _DialerSip!!
    }

@Suppress("ObjectPropertyName")
private var _DialerSip: ImageVector? = null
