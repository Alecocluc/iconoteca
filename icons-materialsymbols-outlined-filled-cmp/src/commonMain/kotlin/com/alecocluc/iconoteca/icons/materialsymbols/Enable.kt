package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Enable: ImageVector
    get() {
        if (_Enable != null) {
            return _Enable!!
        }
        _Enable = ImageVector.Builder(
            name = "Enable",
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
                quadTo(80f, 340f, 166.5f, 231.5f)
                quadTo(253f, 123f, 390f, 90f)
                lineTo(390f, 154f)
                quadTo(279f, 184f, 209.5f, 274.5f)
                quadTo(140f, 365f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 365f, 750.5f, 274.5f)
                quadTo(681f, 184f, 570f, 154f)
                lineTo(570f, 90f)
                quadTo(707f, 123f, 793.5f, 231.5f)
                quadTo(880f, 340f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(480f, 626f)
                lineTo(280f, 426f)
                lineTo(322f, 384f)
                lineTo(450f, 512f)
                lineTo(450f, 81f)
                lineTo(510f, 81f)
                lineTo(510f, 512f)
                lineTo(638f, 384f)
                lineTo(680f, 426f)
                lineTo(480f, 626f)
                close()
            }
        }.build()
        return _Enable!!
    }

@Suppress("ObjectPropertyName")
private var _Enable: ImageVector? = null
