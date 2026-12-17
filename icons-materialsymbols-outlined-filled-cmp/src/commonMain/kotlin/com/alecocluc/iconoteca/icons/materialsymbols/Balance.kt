package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Balance: ImageVector
    get() {
        if (_Balance != null) {
            return _Balance!!
        }
        _Balance = ImageVector.Builder(
            name = "Balance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 296f)
                quadTo(424f, 287f, 403.5f, 266.5f)
                quadTo(383f, 246f, 374f, 220f)
                lineTo(215f, 220f)
                lineTo(340f, 522f)
                quadTo(339f, 567f, 301.5f, 598.5f)
                quadTo(264f, 630f, 210f, 630f)
                quadTo(156f, 630f, 118.5f, 598.5f)
                quadTo(81f, 567f, 80f, 522f)
                lineTo(205f, 220f)
                lineTo(120f, 220f)
                lineTo(120f, 160f)
                lineTo(374f, 160f)
                quadTo(386f, 125f, 415f, 102.5f)
                quadTo(444f, 80f, 480f, 80f)
                quadTo(516f, 80f, 545f, 102.5f)
                quadTo(574f, 125f, 586f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 220f)
                lineTo(755f, 220f)
                lineTo(880f, 522f)
                quadTo(879f, 567f, 841.5f, 598.5f)
                quadTo(804f, 630f, 750f, 630f)
                quadTo(696f, 630f, 658.5f, 598.5f)
                quadTo(621f, 567f, 620f, 522f)
                lineTo(745f, 220f)
                lineTo(586f, 220f)
                quadTo(577f, 246f, 556.5f, 266.5f)
                quadTo(536f, 287f, 510f, 296f)
                lineTo(510f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(675f, 520f)
                lineTo(825f, 520f)
                lineTo(750f, 336f)
                lineTo(675f, 520f)
                close()
                moveTo(135f, 520f)
                lineTo(285f, 520f)
                lineTo(210f, 336f)
                lineTo(135f, 520f)
                close()
                moveTo(480f, 240f)
                quadTo(501f, 240f, 515.5f, 225f)
                quadTo(530f, 210f, 530f, 190f)
                quadTo(530f, 169f, 515.5f, 154.5f)
                quadTo(501f, 140f, 480f, 140f)
                quadTo(460f, 140f, 445f, 154.5f)
                quadTo(430f, 169f, 430f, 190f)
                quadTo(430f, 210f, 445f, 225f)
                quadTo(460f, 240f, 480f, 240f)
                close()
            }
        }.build()
        return _Balance!!
    }

@Suppress("ObjectPropertyName")
private var _Balance: ImageVector? = null
