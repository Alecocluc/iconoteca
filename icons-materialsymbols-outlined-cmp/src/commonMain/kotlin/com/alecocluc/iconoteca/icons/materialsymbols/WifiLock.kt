package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WifiLock: ImageVector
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
                moveTo(723f, 642f)
                lineTo(807f, 642f)
                lineTo(807f, 603f)
                quadTo(807f, 584f, 795.5f, 572.5f)
                quadTo(784f, 561f, 765f, 561f)
                quadTo(746f, 561f, 734.5f, 572.5f)
                quadTo(723f, 584f, 723f, 603f)
                lineTo(723f, 642f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(840f, 481f)
                lineTo(819.5f, 460.5f)
                lineTo(799f, 440f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(480f, 758f)
                lineTo(540f, 698f)
                lineTo(560.5f, 718.5f)
                lineTo(581f, 739f)
                lineTo(480f, 840f)
                close()
                moveTo(480f, 489f)
                close()
            }
        }.build()
        return _WifiLock!!
    }

@Suppress("ObjectPropertyName")
private var _WifiLock: ImageVector? = null
