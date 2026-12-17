package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FolderLimited: ImageVector
    get() {
        if (_FolderLimited != null) {
            return _FolderLimited!!
        }
        _FolderLimited = ImageVector.Builder(
            name = "FolderLimited",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(593f, 623f)
                quadTo(640f, 576f, 640f, 510f)
                quadTo(640f, 444f, 593f, 397f)
                quadTo(546f, 350f, 480f, 350f)
                quadTo(414f, 350f, 367f, 397f)
                quadTo(320f, 444f, 320f, 510f)
                quadTo(320f, 576f, 367f, 623f)
                quadTo(414f, 670f, 480f, 670f)
                quadTo(546f, 670f, 593f, 623f)
                close()
                moveTo(422f, 417f)
                quadTo(435f, 409f, 449.5f, 404.5f)
                quadTo(464f, 400f, 480f, 400f)
                quadTo(526f, 400f, 558f, 432f)
                quadTo(590f, 464f, 590f, 510f)
                quadTo(590f, 526f, 585.5f, 540.5f)
                quadTo(581f, 555f, 573f, 568f)
                lineTo(422f, 417f)
                close()
                moveTo(480f, 620f)
                quadTo(435f, 620f, 402.5f, 587.5f)
                quadTo(370f, 555f, 370f, 510f)
                quadTo(370f, 494f, 374.5f, 479.5f)
                quadTo(379f, 465f, 387f, 452f)
                lineTo(538f, 603f)
                quadTo(525f, 611f, 510.5f, 615.5f)
                quadTo(496f, 620f, 480f, 620f)
                close()
            }
        }.build()
        return _FolderLimited!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLimited: ImageVector? = null
