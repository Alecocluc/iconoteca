package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotificationImportant: ImageVector
    get() {
        if (_NotificationImportant != null) {
            return _NotificationImportant!!
        }
        _NotificationImportant = ImageVector.Builder(
            name = "NotificationImportant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 534f)
                lineTo(510f, 534f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                lineTo(450f, 534f)
                close()
                moveTo(479.98f, 640f)
                quadTo(494f, 640f, 503.5f, 630.52f)
                quadTo(513f, 621.04f, 513f, 607.02f)
                quadTo(513f, 593f, 503.52f, 583.5f)
                quadTo(494.04f, 574f, 480.02f, 574f)
                quadTo(466f, 574f, 456.5f, 583.48f)
                quadTo(447f, 592.96f, 447f, 606.98f)
                quadTo(447f, 621f, 456.48f, 630.5f)
                quadTo(465.96f, 640f, 479.98f, 640f)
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
        return _NotificationImportant!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationImportant: ImageVector? = null
