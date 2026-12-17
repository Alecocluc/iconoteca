package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StrokePartial: ImageVector
    get() {
        if (_StrokePartial != null) {
            return _StrokePartial!!
        }
        _StrokePartial = ImageVector.Builder(
            name = "StrokePartial",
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
                moveTo(752f, 630f)
                lineTo(338f, 630f)
                lineTo(278f, 690f)
                lineTo(714f, 690f)
                quadTo(725f, 676f, 734.5f, 661f)
                quadTo(744f, 646f, 752f, 630f)
                close()
                moveTo(786f, 510f)
                lineTo(459f, 510f)
                lineTo(398f, 570f)
                lineTo(775f, 570f)
                quadTo(779f, 556f, 781.5f, 541f)
                quadTo(784f, 526f, 786f, 510f)
                close()
                moveTo(775f, 390f)
                lineTo(579f, 390f)
                lineTo(519f, 450f)
                lineTo(786f, 450f)
                quadTo(784f, 434f, 781.5f, 419f)
                quadTo(779f, 404f, 775f, 390f)
                close()
                moveTo(708f, 262f)
                lineTo(640f, 330f)
                lineTo(752f, 330f)
                quadTo(743f, 311f, 732f, 294.5f)
                quadTo(721f, 278f, 708f, 262f)
                close()
                moveTo(186f, 698f)
                lineTo(666f, 220f)
                quadTo(621f, 182f, 565.5f, 161f)
                quadTo(510f, 140f, 447f, 140f)
                quadTo(306f, 140f, 206.5f, 239f)
                quadTo(107f, 338f, 107f, 480f)
                quadTo(107f, 543f, 128f, 598f)
                quadTo(149f, 653f, 186f, 698f)
                close()
                moveTo(447f, 820f)
                quadTo(506f, 820f, 558f, 801.5f)
                quadTo(610f, 783f, 653f, 750f)
                lineTo(241f, 750f)
                quadTo(284f, 783f, 336.5f, 801.5f)
                quadTo(389f, 820f, 447f, 820f)
                close()
            }
        }.build()
        return _StrokePartial!!
    }

@Suppress("ObjectPropertyName")
private var _StrokePartial: ImageVector? = null
