package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MailOff: ImageVector
    get() {
        if (_MailOff != null) {
            return _MailOff!!
        }
        _MailOff = ImageVector.Builder(
            name = "MailOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(397f, 483f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(786f, 872f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(55f, 141f)
                lineTo(98f, 98f)
                lineTo(829f, 829f)
                lineTo(786f, 872f)
                close()
                moveTo(880f, 794f)
                lineTo(820f, 734f)
                lineTo(820f, 275f)
                lineTo(543f, 457f)
                lineTo(507f, 421f)
                lineTo(816f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                close()
            }
        }.build()
        return _MailOff!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff: ImageVector? = null
