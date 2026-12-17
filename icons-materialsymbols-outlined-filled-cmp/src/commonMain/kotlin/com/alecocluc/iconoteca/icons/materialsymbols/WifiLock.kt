package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiLock: ImageVector
    get() {
        if (_WifiLock != null) {
            return _WifiLock!!
        }
        _WifiLock = ImageVector.Builder(
            name = "WifiLock",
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
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(827f, 493f)
                quadTo(810f, 487f, 792f, 484f)
                quadTo(774f, 481f, 756f, 482f)
                quadTo(671f, 484f, 611f, 544f)
                quadTo(551f, 604f, 549f, 689f)
                quadTo(548f, 707f, 551f, 725f)
                quadTo(554f, 743f, 560f, 760f)
                lineTo(480f, 840f)
                close()
                moveTo(682f, 840f)
                quadTo(665f, 840f, 653.5f, 828.5f)
                quadTo(642f, 817f, 642f, 800f)
                lineTo(642f, 682f)
                quadTo(642f, 665f, 653.5f, 653.5f)
                quadTo(665f, 642f, 682f, 642f)
                lineTo(683f, 642f)
                lineTo(683f, 603f)
                quadTo(683f, 569f, 707f, 545f)
                quadTo(731f, 521f, 765f, 521f)
                quadTo(799f, 521f, 823f, 545f)
                quadTo(847f, 569f, 847f, 603f)
                lineTo(847f, 642f)
                lineTo(848f, 642f)
                quadTo(865f, 642f, 876.5f, 653.5f)
                quadTo(888f, 665f, 888f, 682f)
                lineTo(888f, 800f)
                quadTo(888f, 817f, 876.5f, 828.5f)
                quadTo(865f, 840f, 848f, 840f)
                lineTo(682f, 840f)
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
        return _WifiLock!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLock: ImageVector? = null
