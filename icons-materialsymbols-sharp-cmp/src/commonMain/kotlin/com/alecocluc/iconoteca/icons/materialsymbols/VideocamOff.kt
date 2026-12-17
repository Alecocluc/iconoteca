package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideocamOff: ImageVector
    get() {
        if (_VideocamOff != null) {
            return _VideocamOff!!
        }
        _VideocamOff = ImageVector.Builder(
            name = "VideocamOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 636f)
                lineTo(660f, 576f)
                lineTo(660f, 220f)
                lineTo(304f, 220f)
                lineTo(244f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                close()
                moveTo(848f, 933f)
                lineTo(39f, 124f)
                lineTo(81f, 82f)
                lineTo(890f, 891f)
                lineTo(848f, 933f)
                close()
                moveTo(484f, 400f)
                close()
                moveTo(397f, 482f)
                close()
                moveTo(159f, 160f)
                lineTo(219f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(660f, 740f)
                lineTo(660f, 661f)
                lineTo(720f, 721f)
                lineTo(720f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(159f, 160f)
                close()
            }
        }.build()
        return _VideocamOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideocamOff: ImageVector? = null
