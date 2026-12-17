package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EditNotifications: ImageVector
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
                lineTo(420f, 80f)
                lineTo(540f, 80f)
                lineTo(540f, 162f)
                quadTo(558f, 166f, 574f, 172.5f)
                quadTo(590f, 179f, 605f, 188f)
                lineTo(559f, 234f)
                quadTo(541f, 225f, 521f, 220.5f)
                quadTo(501f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 548f)
                lineTo(720f, 488f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(480f, 520f)
                close()
                moveTo(480f, 520f)
                lineTo(480f, 397f)
                lineTo(743f, 135f)
                lineTo(865f, 257f)
                lineTo(603f, 520f)
                lineTo(480f, 520f)
                close()
                moveTo(780f, 257f)
                lineTo(743f, 220f)
                lineTo(780f, 257f)
                close()
                moveTo(540f, 460f)
                lineTo(578f, 460f)
                lineTo(699f, 338f)
                lineTo(681f, 319f)
                lineTo(662f, 301f)
                lineTo(540f, 422f)
                lineTo(540f, 460f)
                close()
                moveTo(681f, 319f)
                lineTo(662f, 301f)
                lineTo(699f, 338f)
                lineTo(681f, 319f)
                close()
            }
        }.build()
        return _EditNotifications!!
    }

@Suppress("ObjectPropertyName")
private var _EditNotifications: ImageVector? = null
