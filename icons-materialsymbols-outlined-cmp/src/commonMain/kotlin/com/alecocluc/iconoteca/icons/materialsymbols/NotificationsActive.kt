package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationsActive: ImageVector
    get() {
        if (_NotificationsActive != null) {
            return _NotificationsActive!!
        }
        _NotificationsActive = ImageVector.Builder(
            name = "NotificationsActive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 394f)
                quadTo(120f, 304f, 160f, 229f)
                quadTo(200f, 154f, 267f, 104f)
                lineTo(303f, 152f)
                quadTo(247f, 194f, 213.5f, 256.5f)
                quadTo(180f, 319f, 180f, 394f)
                lineTo(120f, 394f)
                close()
                moveTo(780f, 394f)
                quadTo(780f, 319f, 746.5f, 256.5f)
                quadTo(713f, 194f, 657f, 152f)
                lineTo(693f, 104f)
                quadTo(760f, 154f, 800f, 229f)
                quadTo(840f, 304f, 840f, 394f)
                lineTo(780f, 394f)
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
                quadTo(621f, 179f, 670.5f, 245.5f)
                quadTo(720f, 312f, 720f, 396f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(480f, 458f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(300f, 700f)
                lineTo(660f, 700f)
                lineTo(660f, 396f)
                quadTo(660f, 321f, 607.5f, 268.5f)
                quadTo(555f, 216f, 480f, 216f)
                quadTo(405f, 216f, 352.5f, 268.5f)
                quadTo(300f, 321f, 300f, 396f)
                lineTo(300f, 700f)
                close()
            }
        }.build()
        return _NotificationsActive!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationsActive: ImageVector? = null
