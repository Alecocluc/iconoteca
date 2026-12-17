package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NotificationAdd: ImageVector
    get() {
        if (_NotificationAdd != null) {
            return _NotificationAdd!!
        }
        _NotificationAdd = ImageVector.Builder(
            name = "NotificationAdd",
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
                moveTo(730f, 520f)
                lineTo(730f, 390f)
                lineTo(600f, 390f)
                lineTo(600f, 330f)
                lineTo(730f, 330f)
                lineTo(730f, 200f)
                lineTo(790f, 200f)
                lineTo(790f, 330f)
                lineTo(920f, 330f)
                lineTo(920f, 390f)
                lineTo(790f, 390f)
                lineTo(790f, 520f)
                lineTo(730f, 520f)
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
                quadTo(560f, 167f, 579f, 174.5f)
                quadTo(598f, 182f, 615f, 193f)
                quadTo(580f, 224f, 559.5f, 266.5f)
                quadTo(539f, 309f, 539f, 360f)
                quadTo(539f, 442f, 590.5f, 503f)
                quadTo(642f, 564f, 720f, 578f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
            }
        }.build()
        return _NotificationAdd!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationAdd: ImageVector? = null
