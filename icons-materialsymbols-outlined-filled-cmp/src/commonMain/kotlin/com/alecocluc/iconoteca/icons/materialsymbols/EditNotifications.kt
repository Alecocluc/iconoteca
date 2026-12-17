package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EditNotifications: ImageVector
    get() {
        if (_EditNotifications != null) {
            return _EditNotifications!!
        }
        _EditNotifications = ImageVector.Builder(
            name = "EditNotifications",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 312f, 289.5f, 245.5f)
                quadTo(339f, 179f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(558f, 166f, 574f, 172.5f)
                quadTo(590f, 179f, 605f, 188f)
                lineTo(420f, 372f)
                lineTo(420f, 580f)
                lineTo(628f, 580f)
                lineTo(720f, 488f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(480f, 520f)
                lineTo(480f, 397f)
                lineTo(701f, 177f)
                quadTo(710f, 168f, 721f, 164f)
                quadTo(732f, 160f, 743f, 160f)
                quadTo(755f, 160f, 766f, 164.5f)
                quadTo(777f, 169f, 786f, 178f)
                lineTo(823f, 215f)
                quadTo(832f, 224f, 836f, 235f)
                quadTo(840f, 246f, 840f, 257f)
                quadTo(840f, 268f, 835.5f, 279.5f)
                quadTo(831f, 291f, 822f, 300f)
                lineTo(603f, 520f)
                lineTo(480f, 520f)
                close()
                moveTo(743f, 296f)
                lineTo(780f, 257f)
                lineTo(743f, 220f)
                lineTo(705f, 258f)
                lineTo(743f, 296f)
                close()
            }
        }.build()
        return _EditNotifications!!
    }

@Suppress("ObjectPropertyName")
private var _EditNotifications: ImageVector? = null
