package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Cable: ImageVector
    get() {
        if (_Cable != null) {
            return _Cable!!
        }
        _Cable = ImageVector.Builder(
            name = "Cable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 580f)
                lineTo(200f, 580f)
                lineTo(200f, 270f)
                quadTo(200f, 206f, 247f, 163f)
                quadTo(294f, 120f, 360f, 120f)
                quadTo(423f, 120f, 466.5f, 163.5f)
                quadTo(510f, 207f, 510f, 270f)
                lineTo(510f, 690f)
                quadTo(510f, 728f, 536f, 754f)
                quadTo(562f, 780f, 600f, 780f)
                quadTo(641f, 780f, 670.5f, 754.5f)
                quadTo(700f, 729f, 700f, 690f)
                lineTo(700f, 380f)
                lineTo(620f, 380f)
                lineTo(620f, 200f)
                lineTo(660f, 200f)
                lineTo(660f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 380f)
                lineTo(760f, 380f)
                lineTo(760f, 690f)
                quadTo(760f, 754f, 713f, 797f)
                quadTo(666f, 840f, 600f, 840f)
                quadTo(537f, 840f, 493.5f, 796.5f)
                quadTo(450f, 753f, 450f, 690f)
                lineTo(450f, 270f)
                quadTo(450f, 232f, 424f, 206f)
                quadTo(398f, 180f, 360f, 180f)
                quadTo(319f, 180f, 289.5f, 205.5f)
                quadTo(260f, 231f, 260f, 270f)
                lineTo(260f, 580f)
                lineTo(340f, 580f)
                lineTo(340f, 760f)
                lineTo(300f, 760f)
                lineTo(300f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 760f)
                lineTo(120f, 760f)
                close()
            }
        }.build()
        return _Cable!!
    }

@Suppress("ObjectPropertyName")
private var _Cable: ImageVector? = null
