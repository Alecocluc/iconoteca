package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NetworkWifi2BarLocked: ImageVector
    get() {
        if (_NetworkWifi2BarLocked != null) {
            return _NetworkWifi2BarLocked!!
        }
        _NetworkWifi2BarLocked = ImageVector.Builder(
            name = "NetworkWifi2BarLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(98f, 266f, 221f, 213f)
                quadTo(344f, 160f, 480f, 160f)
                quadTo(616f, 160f, 739f, 213f)
                quadTo(862f, 266f, 960f, 360f)
                lineTo(845f, 475f)
                quadTo(828f, 469f, 811f, 465.5f)
                quadTo(794f, 462f, 777f, 461f)
                lineTo(872f, 366f)
                quadTo(787f, 300f, 687.5f, 260f)
                quadTo(588f, 220f, 480f, 220f)
                quadTo(372f, 220f, 272.5f, 260f)
                quadTo(173f, 300f, 88f, 366f)
                lineTo(273f, 551f)
                quadTo(318f, 516f, 370.5f, 496f)
                quadTo(423f, 476f, 480f, 476f)
                quadTo(518f, 476f, 555f, 485.5f)
                quadTo(592f, 495f, 626f, 512f)
                quadTo(588f, 544f, 567f, 588f)
                quadTo(546f, 632f, 546f, 682f)
                quadTo(546f, 702f, 549.5f, 721.5f)
                quadTo(553f, 741f, 560f, 760f)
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
                moveTo(723f, 642f)
                lineTo(807f, 642f)
                lineTo(807f, 603f)
                quadTo(807f, 584f, 795.5f, 572.5f)
                quadTo(784f, 561f, 765f, 561f)
                quadTo(746f, 561f, 734.5f, 572.5f)
                quadTo(723f, 584f, 723f, 603f)
                lineTo(723f, 642f)
                close()
            }
        }.build()
        return _NetworkWifi2BarLocked!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi2BarLocked: ImageVector? = null
