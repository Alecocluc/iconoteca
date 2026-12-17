package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PermCameraMic: ImageVector
    get() {
        if (_PermCameraMic != null) {
            return _PermCameraMic!!
        }
        _PermCameraMic = ImageVector.Builder(
            name = "PermCameraMic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 243f, 98f, 225f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(342f, 141f)
                quadTo(350f, 130f, 362f, 125f)
                quadTo(374f, 120f, 388f, 120f)
                lineTo(572f, 120f)
                quadTo(586f, 120f, 598f, 125f)
                quadTo(610f, 130f, 618f, 141f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(844f, 207f, 862f, 225f)
                quadTo(880f, 243f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(509f, 840f)
                lineTo(509f, 699f)
                quadTo(589f, 689f, 645f, 634f)
                quadTo(701f, 579f, 711f, 501f)
                quadTo(713f, 490f, 704f, 482f)
                quadTo(695f, 474f, 683f, 474f)
                quadTo(672f, 474f, 662.5f, 481f)
                quadTo(653f, 488f, 651f, 499f)
                quadTo(642f, 560f, 593.5f, 600f)
                quadTo(545f, 640f, 480f, 640f)
                quadTo(416f, 640f, 367.5f, 600.5f)
                quadTo(319f, 561f, 308f, 501f)
                quadTo(306f, 489f, 297f, 481.5f)
                quadTo(288f, 474f, 276f, 474f)
                quadTo(264f, 474f, 255f, 482f)
                quadTo(246f, 490f, 248f, 501f)
                quadTo(258f, 579f, 313.5f, 634f)
                quadTo(369f, 689f, 449f, 699f)
                lineTo(449f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(480f, 540f)
                quadTo(507f, 540f, 526.5f, 520.5f)
                quadTo(546f, 501f, 546f, 474f)
                lineTo(546f, 300f)
                quadTo(546f, 273f, 526.5f, 253.5f)
                quadTo(507f, 234f, 480f, 234f)
                quadTo(452f, 234f, 432.5f, 253f)
                quadTo(413f, 272f, 413f, 300f)
                lineTo(413f, 474f)
                quadTo(413f, 502f, 432.5f, 521f)
                quadTo(452f, 540f, 480f, 540f)
                close()
            }
        }.build()
        return _PermCameraMic!!
    }

@Suppress("ObjectPropertyName")
private var _PermCameraMic: ImageVector? = null
