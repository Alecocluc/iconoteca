package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideocamOff: ImageVector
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
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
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
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(159f, 160f)
                close()
            }
        }.build()
        return _VideocamOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideocamOff: ImageVector? = null
