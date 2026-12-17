package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AccountBalanceWallet: ImageVector
    get() {
        if (_AccountBalanceWallet != null) {
            return _AccountBalanceWallet!!
        }
        _AccountBalanceWallet = ImageVector.Builder(
            name = "AccountBalanceWallet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 234f)
                lineTo(404f, 234f)
                lineTo(404f, 727f)
                lineTo(840f, 727f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(464f, 667f)
                lineTo(464f, 294f)
                lineTo(881f, 294f)
                lineTo(881f, 667f)
                lineTo(464f, 667f)
                close()
                moveTo(696.5f, 524.5f)
                quadTo(716f, 505f, 716f, 479f)
                quadTo(716f, 454f, 696.5f, 435f)
                quadTo(677f, 416f, 652f, 416f)
                quadTo(627f, 416f, 607.5f, 435f)
                quadTo(588f, 454f, 588f, 479f)
                quadTo(588f, 505f, 607.5f, 524.5f)
                quadTo(627f, 544f, 652f, 544f)
                quadTo(677f, 544f, 696.5f, 524.5f)
                close()
            }
        }.build()
        return _AccountBalanceWallet!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalanceWallet: ImageVector? = null
