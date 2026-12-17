package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NoteStackAdd: ImageVector
    get() {
        if (_NoteStackAdd != null) {
            return _NoteStackAdd!!
        }
        _NoteStackAdd = ImageVector.Builder(
            name = "NoteStackAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 820f)
                lineTo(280f, 340f)
                quadTo(280f, 314.94f, 297.5f, 297.47f)
                quadTo(315f, 280f, 340f, 280f)
                lineTo(820f, 280f)
                quadTo(844.75f, 280f, 862.38f, 297.62f)
                quadTo(880f, 315.25f, 880f, 340f)
                lineTo(880f, 655f)
                quadTo(880f, 667.44f, 875f, 678.72f)
                quadTo(870f, 690f, 862f, 698f)
                lineTo(698f, 862f)
                quadTo(690f, 870f, 678.72f, 875f)
                quadTo(667.44f, 880f, 655f, 880f)
                lineTo(340f, 880f)
                quadTo(315.25f, 880f, 297.63f, 862.37f)
                quadTo(280f, 844.75f, 280f, 820f)
                close()
                moveTo(81f, 235f)
                quadTo(76f, 210f, 90.5f, 190.5f)
                quadTo(105f, 171f, 130f, 166f)
                lineTo(603f, 82f)
                quadTo(628f, 77f, 647.5f, 91f)
                quadTo(667f, 105f, 672f, 130f)
                lineTo(688f, 220f)
                lineTo(341f, 220f)
                quadTo(290f, 220f, 255f, 255.25f)
                quadTo(220f, 290.5f, 220f, 340f)
                lineTo(220f, 757f)
                quadTo(200f, 755f, 185f, 742f)
                quadTo(170f, 729f, 166f, 708f)
                lineTo(81f, 235f)
                close()
                moveTo(550f, 610f)
                lineTo(550f, 700f)
                quadTo(550f, 712.75f, 558.68f, 721.37f)
                quadTo(567.35f, 730f, 580.18f, 730f)
                quadTo(593f, 730f, 601.5f, 721.37f)
                quadTo(610f, 712.75f, 610f, 700f)
                lineTo(610f, 610f)
                lineTo(700f, 610f)
                quadTo(712.75f, 610f, 721.38f, 601.32f)
                quadTo(730f, 592.65f, 730f, 579.82f)
                quadTo(730f, 567f, 721.38f, 558.5f)
                quadTo(712.75f, 550f, 700f, 550f)
                lineTo(610f, 550f)
                lineTo(610f, 460f)
                quadTo(610f, 447.25f, 601.32f, 438.62f)
                quadTo(592.65f, 430f, 579.82f, 430f)
                quadTo(567f, 430f, 558.5f, 438.62f)
                quadTo(550f, 447.25f, 550f, 460f)
                lineTo(550f, 550f)
                lineTo(460f, 550f)
                quadTo(447.25f, 550f, 438.63f, 558.68f)
                quadTo(430f, 567.35f, 430f, 580.18f)
                quadTo(430f, 593f, 438.63f, 601.5f)
                quadTo(447.25f, 610f, 460f, 610f)
                lineTo(550f, 610f)
                close()
            }
        }.build()
        return _NoteStackAdd!!
    }

@Suppress("ObjectPropertyName")
private var _NoteStackAdd: ImageVector? = null
