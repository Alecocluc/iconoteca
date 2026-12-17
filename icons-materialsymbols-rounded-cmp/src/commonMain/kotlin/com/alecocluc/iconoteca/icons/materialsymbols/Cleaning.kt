package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Cleaning: ImageVector
    get() {
        if (_Cleaning != null) {
            return _Cleaning!!
        }
        _Cleaning = ImageVector.Builder(
            name = "Cleaning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(418f, 175f)
                lineTo(418f, 140f)
                lineTo(390f, 140f)
                quadTo(377.25f, 140f, 368.63f, 131.32f)
                quadTo(360f, 122.65f, 360f, 109.82f)
                quadTo(360f, 97f, 368.63f, 88.5f)
                quadTo(377.25f, 80f, 390f, 80f)
                lineTo(605f, 80f)
                quadTo(621f, 80f, 630.5f, 89.5f)
                quadTo(640f, 99f, 640f, 115f)
                lineTo(640f, 148f)
                quadTo(640f, 152.17f, 639.5f, 155.08f)
                quadTo(639f, 158f, 637f, 161f)
                lineTo(600f, 235f)
                lineTo(493f, 235f)
                lineTo(493f, 190f)
                lineTo(413.07f, 274.87f)
                quadTo(412f, 276f, 397f, 280f)
                quadTo(388.43f, 280f, 383.71f, 273f)
                quadTo(379f, 266f, 383f, 258f)
                lineTo(418f, 175f)
                close()
                moveTo(380f, 880f)
                quadTo(355.25f, 880f, 337.63f, 862.37f)
                quadTo(320f, 844.75f, 320f, 820f)
                lineTo(320f, 602f)
                quadTo(320f, 594.37f, 321.78f, 587.12f)
                quadTo(323.56f, 579.87f, 328f, 573f)
                lineTo(476f, 306f)
                quadTo(484.06f, 291.58f, 497.61f, 283.29f)
                quadTo(511.15f, 275f, 528f, 275f)
                lineTo(610f, 275f)
                quadTo(622.75f, 275f, 631.38f, 283.62f)
                quadTo(640f, 292.25f, 640f, 305f)
                lineTo(640f, 820f)
                quadTo(640f, 844.75f, 622.38f, 862.37f)
                quadTo(604.75f, 880f, 580f, 880f)
                lineTo(380f, 880f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 335f)
                lineTo(528f, 335f)
                lineTo(380f, 602f)
                lineTo(380f, 820f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(380f, 820f)
                close()
            }
        }.build()
        return _Cleaning!!
    }

@Suppress("ObjectPropertyName")
private var _Cleaning: ImageVector? = null
