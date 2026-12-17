package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FolderSupervised: ImageVector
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
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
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
                lineTo(80f, 800f)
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
