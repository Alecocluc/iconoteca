package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NetworkWifiLocked: ImageVector
    get() {
        if (_NetworkWifiLocked != null) {
            return _NetworkWifiLocked!!
        }
        _NetworkWifiLocked = ImageVector.Builder(
            name = "NetworkWifiLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(723f, 642f)
                lineTo(807f, 642f)
                lineTo(807f, 603f)
                quadTo(807f, 586f, 794.5f, 573.5f)
                quadTo(782f, 561f, 765f, 561f)
                quadTo(748f, 561f, 735.5f, 573.5f)
                quadTo(723f, 586f, 723f, 603f)
                lineTo(723f, 642f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(98f, 266f, 221f, 213f)
                quadTo(344f, 160f, 480f, 160f)
                quadTo(616f, 160f, 739f, 213f)
                quadTo(862f, 266f, 960f, 360f)
                lineTo(844f, 476f)
                quadTo(825f, 468f, 805f, 464.5f)
                quadTo(785f, 461f, 765f, 461f)
                quadTo(674f, 461f, 610f, 525f)
                quadTo(546f, 589f, 546f, 680f)
                quadTo(546f, 700f, 549f, 720.5f)
                quadTo(552f, 741f, 560f, 760f)
                lineTo(480f, 840f)
                close()
                moveTo(642f, 840f)
                lineTo(642f, 642f)
                lineTo(683f, 642f)
                lineTo(683f, 603f)
                quadTo(683f, 569f, 707f, 545f)
                quadTo(731f, 521f, 765f, 521f)
                quadTo(799f, 521f, 823f, 545f)
                quadTo(847f, 569f, 847f, 603f)
                lineTo(847f, 642f)
                lineTo(888f, 642f)
                lineTo(888f, 840f)
                lineTo(642f, 840f)
                close()
                moveTo(130f, 408f)
                quadTo(205f, 348f, 294f, 314f)
                quadTo(383f, 280f, 480f, 280f)
                quadTo(577f, 280f, 666f, 314f)
                quadTo(755f, 348f, 830f, 408f)
                lineTo(872f, 366f)
                quadTo(787f, 300f, 687.5f, 260f)
                quadTo(588f, 220f, 480f, 220f)
                quadTo(372f, 220f, 272.5f, 260f)
                quadTo(173f, 300f, 88f, 366f)
                lineTo(130f, 408f)
                close()
            }
        }.build()
        return _NetworkWifiLocked!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifiLocked: ImageVector? = null
