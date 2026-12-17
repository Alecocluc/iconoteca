package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MailOff: ImageVector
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
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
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
                moveTo(865f, 779f)
                lineTo(820f, 734f)
                lineTo(820f, 275f)
                lineTo(543f, 457f)
                lineTo(507f, 421f)
                lineTo(816f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740.16f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
            }
        }.build()
        return _MailOff!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff: ImageVector? = null
