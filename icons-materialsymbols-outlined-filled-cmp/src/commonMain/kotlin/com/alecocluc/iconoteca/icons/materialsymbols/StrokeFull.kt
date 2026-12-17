package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StrokeFull: ImageVector
    get() {
        if (_StrokeFull != null) {
            return _StrokeFull!!
        }
        _StrokeFull = ImageVector.Builder(
            name = "StrokeFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(447f, 880f)
                quadTo(365f, 880f, 292f, 848.5f)
                quadTo(219f, 817f, 164.5f, 762.5f)
                quadTo(110f, 708f, 78.5f, 635f)
                quadTo(47f, 562f, 47f, 480f)
                quadTo(47f, 397f, 78.5f, 324f)
                quadTo(110f, 251f, 164.5f, 197f)
                quadTo(219f, 143f, 292f, 111.5f)
                quadTo(365f, 80f, 447f, 80f)
                quadTo(530f, 80f, 603f, 111.5f)
                quadTo(676f, 143f, 730f, 197f)
                quadTo(784f, 251f, 815.5f, 324f)
                quadTo(847f, 397f, 847f, 480f)
                quadTo(847f, 562f, 815.5f, 635f)
                quadTo(784f, 708f, 730f, 762.5f)
                quadTo(676f, 817f, 603f, 848.5f)
                quadTo(530f, 880f, 447f, 880f)
                close()
                moveTo(494f, 817f)
                quadTo(607f, 801f, 687.5f, 720.5f)
                quadTo(768f, 640f, 784f, 527f)
                lineTo(494f, 817f)
                close()
                moveTo(111f, 431f)
                lineTo(398f, 144f)
                quadTo(286f, 161f, 207f, 240f)
                quadTo(128f, 319f, 111f, 431f)
                close()
                moveTo(125f, 588f)
                lineTo(556f, 158f)
                quadTo(539f, 152f, 521.5f, 148f)
                quadTo(504f, 144f, 486f, 142f)
                lineTo(109f, 519f)
                quadTo(111f, 537f, 115f, 554f)
                quadTo(119f, 571f, 125f, 588f)
                close()
                moveTo(186f, 698f)
                lineTo(665f, 219f)
                quadTo(653f, 209f, 640.5f, 200.5f)
                quadTo(628f, 192f, 614f, 184f)
                lineTo(151f, 647f)
                quadTo(159f, 661f, 167.5f, 673.5f)
                quadTo(176f, 686f, 186f, 698f)
                close()
                moveTo(280f, 776f)
                lineTo(743f, 312f)
                quadTo(735f, 298f, 726.5f, 286f)
                quadTo(718f, 274f, 708f, 262f)
                lineTo(230f, 741f)
                quadTo(242f, 751f, 254f, 759.5f)
                quadTo(266f, 768f, 280f, 776f)
                close()
                moveTo(408f, 818f)
                lineTo(785f, 441f)
                quadTo(783f, 423f, 779f, 405.5f)
                quadTo(775f, 388f, 769f, 371f)
                lineTo(338f, 802f)
                quadTo(355f, 808f, 372.5f, 812f)
                quadTo(390f, 816f, 408f, 818f)
                close()
            }
        }.build()
        return _StrokeFull!!
    }

@Suppress("ObjectPropertyName")
private var _StrokeFull: ImageVector? = null
