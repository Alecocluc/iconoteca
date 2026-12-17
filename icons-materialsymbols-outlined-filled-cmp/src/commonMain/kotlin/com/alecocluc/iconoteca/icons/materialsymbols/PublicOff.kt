package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PublicOff: ImageVector
    get() {
        if (_PublicOff != null) {
            return _PublicOff!!
        }
        _PublicOff = ImageVector.Builder(
            name = "PublicOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(717f, 803f)
                quadTo(667f, 840f, 607f, 860f)
                quadTo(547f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 413f, 100f, 353f)
                quadTo(120f, 293f, 157f, 243f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(437f, 819f)
                lineTo(437f, 737f)
                quadTo(402f, 737f, 378f, 711f)
                quadTo(354f, 685f, 354f, 650f)
                lineTo(354f, 606f)
                lineTo(149f, 401f)
                quadTo(144f, 421f, 142f, 440.5f)
                quadTo(140f, 460f, 140f, 480f)
                quadTo(140f, 610f, 224.5f, 707f)
                quadTo(309f, 804f, 437f, 819f)
                close()
                moveTo(803f, 717f)
                lineTo(760f, 674f)
                quadTo(789f, 631f, 804.5f, 581.5f)
                quadTo(820f, 532f, 820f, 480f)
                quadTo(820f, 374f, 762f, 287.5f)
                quadTo(704f, 201f, 607f, 161f)
                lineTo(607f, 179f)
                quadTo(607f, 214f, 583f, 240f)
                quadTo(559f, 266f, 524f, 266f)
                lineTo(437f, 266f)
                lineTo(437f, 351f)
                lineTo(243f, 157f)
                quadTo(293f, 120f, 353f, 100f)
                quadTo(413f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 547f, 860f, 607f)
                quadTo(840f, 667f, 803f, 717f)
                close()
            }
        }.build()
        return _PublicOff!!
    }

@Suppress("ObjectPropertyName")
private var _PublicOff: ImageVector? = null
