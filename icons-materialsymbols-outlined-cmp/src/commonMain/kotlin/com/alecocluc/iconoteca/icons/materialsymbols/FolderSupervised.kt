package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderSupervised: ImageVector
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
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 440f)
                lineTo(140f, 420f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 474f)
                quadTo(866f, 463f, 851.5f, 455f)
                quadTo(837f, 447f, 820f, 440f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(468f, 740f)
                quadTo(472f, 756f, 477f, 771f)
                quadTo(482f, 786f, 490f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(561f, 800f)
                lineTo(561f, 781f)
                quadTo(561f, 739f, 603.5f, 716f)
                quadTo(646f, 693f, 721f, 693f)
                quadTo(796f, 693f, 838.5f, 716f)
                quadTo(881f, 739f, 881f, 781f)
                lineTo(881f, 800f)
                lineTo(561f, 800f)
                close()
                moveTo(669.5f, 604.58f)
                quadTo(648f, 583.16f, 648f, 553.08f)
                quadTo(648f, 523f, 669.42f, 501.5f)
                quadTo(690.84f, 480f, 720.92f, 480f)
                quadTo(751f, 480f, 772.5f, 501.42f)
                quadTo(794f, 522.84f, 794f, 552.92f)
                quadTo(794f, 583f, 772.58f, 604.5f)
                quadTo(751.16f, 626f, 721.08f, 626f)
                quadTo(691f, 626f, 669.5f, 604.58f)
                close()
            }
        }.build()
        return _FolderSupervised!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSupervised: ImageVector? = null
