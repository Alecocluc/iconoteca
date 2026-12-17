package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DraftOrders: ImageVector
    get() {
        if (_DraftOrders != null) {
            return _DraftOrders!!
        }
        _DraftOrders = ImageVector.Builder(
            name = "DraftOrders",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(320f, 610f)
                lineTo(320f, 529f)
                quadTo(320f, 523f, 322f, 518f)
                quadTo(324f, 513f, 329f, 508f)
                lineTo(541f, 297f)
                quadTo(550f, 288f, 561f, 284f)
                quadTo(572f, 280f, 583f, 280f)
                quadTo(595f, 280f, 606f, 284.5f)
                quadTo(617f, 289f, 626f, 298f)
                lineTo(663f, 335f)
                quadTo(672f, 344f, 676f, 355f)
                quadTo(680f, 366f, 680f, 377f)
                quadTo(680f, 388f, 675.5f, 399.5f)
                quadTo(671f, 411f, 662f, 420f)
                lineTo(452f, 631f)
                quadTo(447f, 636f, 442f, 638f)
                quadTo(437f, 640f, 431f, 640f)
                lineTo(350f, 640f)
                quadTo(337f, 640f, 328.5f, 631.5f)
                quadTo(320f, 623f, 320f, 610f)
                close()
                moveTo(620f, 377f)
                lineTo(583f, 340f)
                lineTo(620f, 377f)
                close()
                moveTo(380f, 580f)
                lineTo(418f, 580f)
                lineTo(539f, 458f)
                lineTo(521f, 439f)
                lineTo(502f, 421f)
                lineTo(380f, 542f)
                lineTo(380f, 580f)
                close()
                moveTo(521f, 439f)
                lineTo(502f, 421f)
                lineTo(539f, 458f)
                lineTo(521f, 439f)
                close()
            }
        }.build()
        return _DraftOrders!!
    }

@Suppress("ObjectPropertyName")
private var _DraftOrders: ImageVector? = null
