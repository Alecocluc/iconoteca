package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MailAsterisk: ImageVector
    get() {
        if (_MailAsterisk != null) {
            return _MailAsterisk!!
        }
        _MailAsterisk = ImageVector.Builder(
            name = "MailAsterisk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(480f, 433f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(480f, 433f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                lineTo(880f, 566f)
                lineTo(820f, 566f)
                lineTo(820f, 280f)
                lineTo(480f, 497f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(546f, 740f)
                lineTo(546f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(711f, 915f)
                lineTo(659f, 885f)
                lineTo(708f, 800f)
                lineTo(610f, 800f)
                lineTo(610f, 740f)
                lineTo(708f, 740f)
                lineTo(659f, 655f)
                lineTo(711f, 625f)
                lineTo(760f, 710f)
                lineTo(809f, 625f)
                lineTo(861f, 655f)
                lineTo(812f, 740f)
                lineTo(910f, 740f)
                lineTo(910f, 800f)
                lineTo(812f, 800f)
                lineTo(861f, 885f)
                lineTo(809f, 915f)
                lineTo(760f, 830f)
                lineTo(711f, 915f)
                close()
            }
        }.build()
        return _MailAsterisk!!
    }

@Suppress("ObjectPropertyName")
private var _MailAsterisk: ImageVector? = null
