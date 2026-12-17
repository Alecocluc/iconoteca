package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MusicNote: ImageVector
    get() {
        if (_MusicNote != null) {
            return _MusicNote!!
        }
        _MusicNote = ImageVector.Builder(
            name = "MusicNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(286.5f, 796.5f)
                quadTo(243f, 753f, 243f, 690f)
                quadTo(243f, 627f, 286.5f, 583.5f)
                quadTo(330f, 540f, 393f, 540f)
                quadTo(421f, 540f, 443.5f, 548f)
                quadTo(466f, 556f, 483f, 570f)
                lineTo(483f, 150f)
                quadTo(483f, 137f, 491.5f, 128.5f)
                quadTo(500f, 120f, 513f, 120f)
                lineTo(687f, 120f)
                quadTo(700f, 120f, 708.5f, 128.5f)
                quadTo(717f, 137f, 717f, 150f)
                lineTo(717f, 225f)
                quadTo(717f, 238f, 708.5f, 246.5f)
                quadTo(700f, 255f, 687f, 255f)
                lineTo(543f, 255f)
                lineTo(543f, 690f)
                quadTo(543f, 753f, 499.5f, 796.5f)
                quadTo(456f, 840f, 393f, 840f)
                quadTo(330f, 840f, 286.5f, 796.5f)
                close()
            }
        }.build()
        return _MusicNote!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote: ImageVector? = null
