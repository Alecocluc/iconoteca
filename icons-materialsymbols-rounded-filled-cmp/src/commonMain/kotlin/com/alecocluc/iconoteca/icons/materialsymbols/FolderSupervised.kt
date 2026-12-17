package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FolderSupervised: ImageVector
    get() {
        if (_FolderSupervised != null) {
            return _FolderSupervised!!
        }
        _FolderSupervised = ImageVector.Builder(
            name = "FolderSupervised",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408f, 160f, 419.5f, 165f)
                quadTo(431f, 170f, 439f, 178f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 432f)
                quadTo(880f, 446f, 868.5f, 452f)
                quadTo(857f, 458f, 845f, 451f)
                quadTo(816f, 436f, 785f, 428f)
                quadTo(754f, 420f, 721f, 420f)
                quadTo(609f, 420f, 535f, 497.5f)
                quadTo(461f, 575f, 461f, 680f)
                quadTo(461f, 702f, 464.5f, 723.5f)
                quadTo(468f, 745f, 475f, 765f)
                quadTo(480f, 778f, 472.5f, 789f)
                quadTo(465f, 800f, 452f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(591f, 800f)
                quadTo(578f, 800f, 569.5f, 791.5f)
                quadTo(561f, 783f, 561f, 770f)
                quadTo(561f, 737f, 603.5f, 715f)
                quadTo(646f, 693f, 721f, 693f)
                quadTo(796f, 693f, 838.5f, 715f)
                quadTo(881f, 737f, 881f, 770f)
                quadTo(881f, 783f, 872.5f, 791.5f)
                quadTo(864f, 800f, 851f, 800f)
                lineTo(591f, 800f)
                close()
                moveTo(669.5f, 604.5f)
                quadTo(648f, 583f, 648f, 553f)
                quadTo(648f, 523f, 669.5f, 501.5f)
                quadTo(691f, 480f, 721f, 480f)
                quadTo(751f, 480f, 772.5f, 501.5f)
                quadTo(794f, 523f, 794f, 553f)
                quadTo(794f, 583f, 772.5f, 604.5f)
                quadTo(751f, 626f, 721f, 626f)
                quadTo(691f, 626f, 669.5f, 604.5f)
                close()
            }
        }.build()
        return _FolderSupervised!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSupervised: ImageVector? = null
