package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AccountBalanceWallet: ImageVector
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
                moveTo(180f, 727f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 727f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 314f)
                lineTo(780f, 314f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 647f)
                lineTo(840f, 647f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(538f, 667f)
                quadTo(507.48f, 667f, 485.74f, 645.56f)
                quadTo(464f, 624.11f, 464f, 594f)
                lineTo(464f, 367f)
                quadTo(464f, 336.89f, 485.74f, 315.44f)
                quadTo(507.48f, 294f, 538f, 294f)
                lineTo(808f, 294f)
                quadTo(838.53f, 294f, 860.26f, 315.44f)
                quadTo(882f, 336.89f, 882f, 367f)
                lineTo(882f, 594f)
                quadTo(882f, 624.11f, 860.26f, 645.56f)
                quadTo(838.53f, 667f, 808f, 667f)
                lineTo(538f, 667f)
                close()
                moveTo(822f, 607f)
                lineTo(822f, 354f)
                lineTo(524f, 354f)
                lineTo(524f, 607f)
                lineTo(822f, 607f)
                close()
                moveTo(697.5f, 525.04f)
                quadTo(716f, 506.08f, 716f, 479f)
                quadTo(716f, 452.75f, 697f, 434.37f)
                quadTo(678f, 416f, 652f, 416f)
                quadTo(626f, 416f, 607f, 434.37f)
                quadTo(588f, 452.75f, 588f, 479f)
                quadTo(588f, 506.08f, 606.74f, 525.04f)
                quadTo(625.47f, 544f, 652.24f, 544f)
                quadTo(679f, 544f, 697.5f, 525.04f)
                close()
            }
        }.build()
        return _AccountBalanceWallet!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalanceWallet: ImageVector? = null
