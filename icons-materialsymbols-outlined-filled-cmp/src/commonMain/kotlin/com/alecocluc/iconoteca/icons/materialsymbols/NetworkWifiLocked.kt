package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkWifiLocked: ImageVector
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
                lineTo(807f, 602.7f)
                quadTo(807f, 586f, 794.5f, 573.5f)
                quadTo(782f, 561f, 765f, 561f)
                quadTo(748f, 561f, 735.5f, 573.5f)
                quadTo(723f, 586f, 723f, 602.7f)
                lineTo(723f, 642f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(98f, 266f, 221f, 213f)
                quadTo(344f, 160f, 480f, 160f)
                quadTo(616f, 160f, 739f, 213f)
                quadTo(862f, 266f, 960f, 360f)
                lineTo(844f, 476f)
                quadTo(825.41f, 468.14f, 805.21f, 464.57f)
                quadTo(785f, 461f, 765f, 461f)
                quadTo(673.75f, 461f, 609.88f, 524.87f)
                quadTo(546f, 588.75f, 546f, 680f)
                quadTo(546f, 700f, 549f, 720.5f)
                quadTo(552f, 741f, 560f, 760f)
                lineTo(480f, 840f)
                close()
                moveTo(682f, 840f)
                quadTo(665f, 840f, 653.5f, 828.61f)
                quadTo(642f, 817.23f, 642f, 800.4f)
                lineTo(642f, 681.6f)
                quadTo(642f, 664.77f, 653.5f, 653.39f)
                quadTo(665f, 642f, 682f, 642f)
                lineTo(683f, 642f)
                lineTo(683f, 603f)
                quadTo(683f, 569.17f, 707.12f, 545.09f)
                quadTo(731.25f, 521f, 765.12f, 521f)
                quadTo(799f, 521f, 823f, 545.09f)
                quadTo(847f, 569.17f, 847f, 603f)
                lineTo(847f, 642f)
                lineTo(848f, 642f)
                quadTo(865f, 642f, 876.5f, 653.39f)
                quadTo(888f, 664.77f, 888f, 681.6f)
                lineTo(888f, 800.4f)
                quadTo(888f, 817.23f, 876.5f, 828.61f)
                quadTo(865f, 840f, 848f, 840f)
                lineTo(682f, 840f)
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
