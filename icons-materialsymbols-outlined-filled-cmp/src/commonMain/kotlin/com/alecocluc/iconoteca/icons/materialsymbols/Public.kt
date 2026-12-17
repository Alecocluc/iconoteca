package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Public: ImageVector
    get() {
        if (_Public != null) {
            return _Public!!
        }
        _Public = ImageVector.Builder(
            name = "Public",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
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
                moveTo(731f, 711f)
                quadTo(775f, 663f, 797.5f, 603.5f)
                quadTo(820f, 544f, 820f, 480f)
                quadTo(820f, 374f, 762f, 287.5f)
                quadTo(704f, 201f, 607f, 161f)
                lineTo(607f, 179f)
                quadTo(607f, 214f, 583f, 240f)
                quadTo(559f, 266f, 524f, 266f)
                lineTo(437f, 266f)
                lineTo(437f, 353f)
                quadTo(437f, 370f, 423.5f, 381f)
                quadTo(410f, 392f, 393f, 392f)
                lineTo(310f, 392f)
                lineTo(310f, 480f)
                lineTo(568f, 480f)
                quadTo(585f, 480f, 596f, 493f)
                quadTo(607f, 506f, 607f, 523f)
                lineTo(607f, 650f)
                lineTo(650f, 650f)
                quadTo(679f, 650f, 701f, 667f)
                quadTo(723f, 684f, 731f, 711f)
                close()
            }
        }.build()
        return _Public!!
    }

@Suppress("ObjectPropertyName")
private var _Public: ImageVector? = null
