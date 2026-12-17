package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CancelPresentation: ImageVector
    get() {
        if (_CancelPresentation != null) {
            return _CancelPresentation!!
        }
        _CancelPresentation = ImageVector.Builder(
            name = "CancelPresentation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 480f)
                lineTo(337f, 581f)
                quadTo(328f, 590f, 328f, 602f)
                quadTo(328f, 614f, 337f, 623f)
                quadTo(346f, 632f, 358f, 632f)
                quadTo(370f, 632f, 379f, 623f)
                lineTo(480f, 522f)
                lineTo(581f, 623f)
                quadTo(590f, 632f, 602f, 632f)
                quadTo(614f, 632f, 623f, 623f)
                quadTo(632f, 614f, 632f, 602f)
                quadTo(632f, 590f, 623f, 581f)
                lineTo(522f, 480f)
                lineTo(623f, 379f)
                quadTo(632f, 370f, 632f, 358f)
                quadTo(632f, 346f, 623f, 337f)
                quadTo(614f, 328f, 602f, 328f)
                quadTo(590f, 328f, 581f, 337f)
                lineTo(480f, 438f)
                lineTo(379f, 337f)
                quadTo(370f, 328f, 358f, 328f)
                quadTo(346f, 328f, 337f, 337f)
                quadTo(328f, 346f, 328f, 358f)
                quadTo(328f, 370f, 337f, 379f)
                lineTo(438f, 480f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _CancelPresentation!!
    }

@Suppress("ObjectPropertyName")
private var _CancelPresentation: ImageVector? = null
