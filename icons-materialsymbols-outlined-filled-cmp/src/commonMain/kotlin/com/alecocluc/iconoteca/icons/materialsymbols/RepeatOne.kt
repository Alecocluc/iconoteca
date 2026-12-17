package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RepeatOne: ImageVector
    get() {
        if (_RepeatOne != null) {
            return _RepeatOne!!
        }
        _RepeatOne = ImageVector.Builder(
            name = "RepeatOne",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(466f, 598f)
                lineTo(466f, 409f)
                lineTo(410f, 409f)
                lineTo(410f, 360f)
                lineTo(515f, 360f)
                lineTo(515f, 598f)
                lineTo(466f, 598f)
                close()
                moveTo(280f, 880f)
                lineTo(120f, 720f)
                lineTo(280f, 560f)
                lineTo(322f, 604f)
                lineTo(236f, 690f)
                lineTo(700f, 690f)
                lineTo(700f, 530f)
                lineTo(760f, 530f)
                lineTo(760f, 750f)
                lineTo(236f, 750f)
                lineTo(322f, 836f)
                lineTo(280f, 880f)
                close()
                moveTo(200f, 430f)
                lineTo(200f, 210f)
                lineTo(724f, 210f)
                lineTo(638f, 124f)
                lineTo(680f, 80f)
                lineTo(840f, 240f)
                lineTo(680f, 400f)
                lineTo(638f, 356f)
                lineTo(724f, 270f)
                lineTo(260f, 270f)
                lineTo(260f, 430f)
                lineTo(200f, 430f)
                close()
            }
        }.build()
        return _RepeatOne!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOne: ImageVector? = null
