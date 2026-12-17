package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AccountBalanceWallet: ImageVector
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
                moveTo(180f, 840f)
                quadTo(157f, 840f, 138.5f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 157f, 138.5f, 138.5f)
                quadTo(157f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138.5f)
                quadTo(840f, 157f, 840f, 180f)
                lineTo(840f, 234f)
                lineTo(538f, 234f)
                quadTo(480f, 234f, 442f, 272f)
                quadTo(404f, 310f, 404f, 367f)
                lineTo(404f, 594f)
                quadTo(404f, 651f, 442f, 689f)
                quadTo(480f, 727f, 538f, 727f)
                lineTo(840f, 727f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(538f, 667f)
                quadTo(504f, 667f, 484f, 647f)
                quadTo(464f, 627f, 464f, 594f)
                lineTo(464f, 367f)
                quadTo(464f, 333f, 484f, 313.5f)
                quadTo(504f, 294f, 538f, 294f)
                lineTo(807f, 294f)
                quadTo(841f, 294f, 861f, 313.5f)
                quadTo(881f, 333f, 881f, 367f)
                lineTo(881f, 594f)
                quadTo(881f, 627f, 861f, 647f)
                quadTo(841f, 667f, 807f, 667f)
                lineTo(538f, 667f)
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
