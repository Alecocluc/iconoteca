package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Shuffle: ImageVector
    get() {
        if (_Shuffle != null) {
            return _Shuffle!!
        }
        _Shuffle = ImageVector.Builder(
            name = "Shuffle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 800f)
                lineTo(576f, 740f)
                lineTo(696f, 740f)
                lineTo(522f, 567f)
                lineTo(564f, 524f)
                lineTo(740f, 698f)
                lineTo(740f, 577f)
                lineTo(800f, 577f)
                lineTo(800f, 800f)
                lineTo(576f, 800f)
                close()
                moveTo(202f, 800f)
                lineTo(160f, 757f)
                lineTo(698f, 220f)
                lineTo(576f, 220f)
                lineTo(576f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 383f)
                lineTo(740f, 383f)
                lineTo(740f, 263f)
                lineTo(202f, 800f)
                close()
                moveTo(395f, 437f)
                lineTo(160f, 203f)
                lineTo(203f, 160f)
                lineTo(438f, 394f)
                lineTo(395f, 437f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
