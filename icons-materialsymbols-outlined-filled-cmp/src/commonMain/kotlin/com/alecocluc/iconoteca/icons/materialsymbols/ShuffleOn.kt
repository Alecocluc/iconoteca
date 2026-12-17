package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShuffleOn: ImageVector
    get() {
        if (_ShuffleOn != null) {
            return _ShuffleOn!!
        }
        _ShuffleOn = ImageVector.Builder(
            name = "ShuffleOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 920f)
                quadTo(76f, 920f, 58f, 902f)
                quadTo(40f, 884f, 40f, 860f)
                lineTo(40f, 99f)
                quadTo(40f, 76f, 58f, 57.5f)
                quadTo(76f, 39f, 100f, 39f)
                lineTo(861f, 39f)
                quadTo(884f, 39f, 902.5f, 57.5f)
                quadTo(921f, 76f, 921f, 99f)
                lineTo(921f, 860f)
                quadTo(921f, 884f, 902.5f, 902f)
                quadTo(884f, 920f, 861f, 920f)
                lineTo(100f, 920f)
                close()
                moveTo(576f, 800f)
                lineTo(800f, 800f)
                lineTo(800f, 577f)
                lineTo(740f, 577f)
                lineTo(740f, 698f)
                lineTo(564f, 524f)
                lineTo(522f, 567f)
                lineTo(696f, 740f)
                lineTo(576f, 740f)
                lineTo(576f, 800f)
                close()
                moveTo(202f, 800f)
                lineTo(740f, 263f)
                lineTo(740f, 383f)
                lineTo(800f, 383f)
                lineTo(800f, 160f)
                lineTo(576f, 160f)
                lineTo(576f, 220f)
                lineTo(698f, 220f)
                lineTo(160f, 757f)
                lineTo(202f, 800f)
                close()
                moveTo(395f, 437f)
                lineTo(438f, 394f)
                lineTo(203f, 160f)
                lineTo(160f, 203f)
                lineTo(395f, 437f)
                close()
            }
        }.build()
        return _ShuffleOn!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleOn: ImageVector? = null
