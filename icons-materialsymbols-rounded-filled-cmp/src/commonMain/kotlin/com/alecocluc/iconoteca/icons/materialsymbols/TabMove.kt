package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TabMove: ImageVector
    get() {
        if (_TabMove != null) {
            return _TabMove!!
        }
        _TabMove = ImageVector.Builder(
            name = "TabMove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 628f)
                quadTo(120f, 615f, 128.5f, 606.5f)
                quadTo(137f, 598f, 150f, 598f)
                quadTo(163f, 598f, 171.5f, 606.5f)
                quadTo(180f, 615f, 180f, 628f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 237f)
                lineTo(180f, 237f)
                lineTo(180f, 388f)
                quadTo(180f, 401f, 171.5f, 409.5f)
                quadTo(163f, 418f, 150f, 418f)
                quadTo(137f, 418f, 128.5f, 409.5f)
                quadTo(120f, 401f, 120f, 388f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(511f, 538f)
                lineTo(150f, 538f)
                quadTo(137f, 538f, 128.5f, 529.5f)
                quadTo(120f, 521f, 120f, 508f)
                quadTo(120f, 495f, 128.5f, 486.5f)
                quadTo(137f, 478f, 150f, 478f)
                lineTo(511f, 478f)
                lineTo(439f, 405f)
                quadTo(431f, 396f, 430.5f, 384f)
                quadTo(430f, 372f, 439f, 363f)
                quadTo(448f, 354f, 460f, 354f)
                quadTo(472f, 354f, 481f, 363f)
                lineTo(605f, 487f)
                quadTo(614f, 496f, 614f, 508.5f)
                quadTo(614f, 521f, 605f, 530f)
                lineTo(481f, 654f)
                quadTo(472f, 663f, 460f, 662.5f)
                quadTo(448f, 662f, 439f, 653f)
                quadTo(430f, 644f, 430.5f, 632.5f)
                quadTo(431f, 621f, 439f, 612f)
                lineTo(511f, 538f)
                close()
            }
        }.build()
        return _TabMove!!
    }

@Suppress("ObjectPropertyName")
private var _TabMove: ImageVector? = null
