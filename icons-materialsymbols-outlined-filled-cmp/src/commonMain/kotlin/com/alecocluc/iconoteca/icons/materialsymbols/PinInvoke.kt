package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PinInvoke: ImageVector
    get() {
        if (_PinInvoke != null) {
            return _PinInvoke!!
        }
        _PinInvoke = ImageVector.Builder(
            name = "PinInvoke",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(600f, 160f)
                lineTo(600f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 440f)
                lineTo(880f, 440f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(395f, 648f)
                lineTo(353f, 605f)
                lineTo(498f, 460f)
                lineTo(394f, 460f)
                lineTo(394f, 400f)
                lineTo(600f, 400f)
                lineTo(600f, 606f)
                lineTo(540f, 606f)
                lineTo(540f, 503f)
                lineTo(395f, 648f)
                close()
                moveTo(770f, 380f)
                quadTo(725f, 380f, 692.5f, 347.92f)
                quadTo(660f, 315.83f, 660f, 270f)
                quadTo(660f, 225f, 692.5f, 192.5f)
                quadTo(725f, 160f, 770.5f, 160f)
                quadTo(816f, 160f, 848f, 192.5f)
                quadTo(880f, 225f, 880f, 270.5f)
                quadTo(880f, 316f, 847.92f, 348f)
                quadTo(815.83f, 380f, 770f, 380f)
                close()
            }
        }.build()
        return _PinInvoke!!
    }

@Suppress("ObjectPropertyName")
private var _PinInvoke: ImageVector? = null
