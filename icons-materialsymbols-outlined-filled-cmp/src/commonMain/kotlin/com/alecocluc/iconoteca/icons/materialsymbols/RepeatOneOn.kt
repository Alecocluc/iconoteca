package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RepeatOneOn: ImageVector
    get() {
        if (_RepeatOneOn != null) {
            return _RepeatOneOn!!
        }
        _RepeatOneOn = ImageVector.Builder(
            name = "RepeatOneOn",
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
                moveTo(280f, 880f)
                lineTo(322f, 836f)
                lineTo(236f, 750f)
                lineTo(760f, 750f)
                lineTo(760f, 530f)
                lineTo(700f, 530f)
                lineTo(700f, 690f)
                lineTo(236f, 690f)
                lineTo(322f, 604f)
                lineTo(280f, 560f)
                lineTo(120f, 720f)
                lineTo(280f, 880f)
                close()
                moveTo(200f, 430f)
                lineTo(260f, 430f)
                lineTo(260f, 270f)
                lineTo(724f, 270f)
                lineTo(638f, 356f)
                lineTo(680f, 400f)
                lineTo(840f, 240f)
                lineTo(680f, 80f)
                lineTo(638f, 124f)
                lineTo(724f, 210f)
                lineTo(200f, 210f)
                lineTo(200f, 430f)
                close()
                moveTo(466f, 598f)
                lineTo(515f, 598f)
                lineTo(515f, 360f)
                lineTo(410f, 360f)
                lineTo(410f, 409f)
                lineTo(466f, 409f)
                lineTo(466f, 598f)
                close()
            }
        }.build()
        return _RepeatOneOn!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOneOn: ImageVector? = null
