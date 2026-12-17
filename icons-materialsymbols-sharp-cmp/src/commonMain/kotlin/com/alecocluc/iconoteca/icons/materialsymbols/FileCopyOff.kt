package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FileCopyOff: ImageVector
    get() {
        if (_FileCopyOff != null) {
            return _FileCopyOff!!
        }
        _FileCopyOff = ImageVector.Builder(
            name = "FileCopyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 759f)
                lineTo(780f, 699f)
                lineTo(780f, 298f)
                lineTo(578f, 298f)
                lineTo(578f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 179f)
                lineTo(200f, 119f)
                lineTo(200f, 40f)
                lineTo(608f, 40f)
                lineTo(840f, 272f)
                lineTo(840f, 759f)
                close()
                moveTo(260f, 740f)
                lineTo(654f, 740f)
                lineTo(260f, 346f)
                lineTo(260f, 740f)
                close()
                moveTo(834f, 920f)
                lineTo(714f, 800f)
                lineTo(200f, 800f)
                lineTo(200f, 286f)
                lineTo(41f, 127f)
                lineTo(84f, 84f)
                lineTo(877f, 877f)
                lineTo(834f, 920f)
                close()
                moveTo(520f, 399f)
                close()
                moveTo(457f, 543f)
                close()
                moveTo(80f, 920f)
                lineTo(80f, 281f)
                lineTo(140f, 281f)
                lineTo(140f, 860f)
                lineTo(678f, 860f)
                lineTo(678f, 920f)
                lineTo(80f, 920f)
                close()
            }
        }.build()
        return _FileCopyOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileCopyOff: ImageVector? = null
