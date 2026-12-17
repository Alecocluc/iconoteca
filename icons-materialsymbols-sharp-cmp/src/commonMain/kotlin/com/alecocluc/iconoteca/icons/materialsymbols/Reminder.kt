package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Reminder: ImageVector
    get() {
        if (_Reminder != null) {
            return _Reminder!!
        }
        _Reminder = ImageVector.Builder(
            name = "Reminder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 340f)
                lineTo(320f, 340f)
                lineTo(320f, 280f)
                quadTo(320f, 254.5f, 302.5f, 237.25f)
                quadTo(285f, 220f, 260f, 220f)
                quadTo(235f, 220f, 217.5f, 237.5f)
                quadTo(200f, 255f, 200f, 280f)
                quadTo(200f, 305f, 217.25f, 322.5f)
                quadTo(234.5f, 340f, 260f, 340f)
                close()
                moveTo(440f, 340f)
                quadTo(465.5f, 340f, 482.75f, 322.5f)
                quadTo(500f, 305f, 500f, 280f)
                quadTo(500f, 255f, 482.5f, 237.5f)
                quadTo(465f, 220f, 440f, 220f)
                quadTo(415f, 220f, 397.5f, 237.25f)
                quadTo(380f, 254.5f, 380f, 280f)
                lineTo(380f, 340f)
                lineTo(440f, 340f)
                close()
                moveTo(575f, 660f)
                close()
                moveTo(800f, 880f)
                lineTo(381f, 880f)
                lineTo(127f, 557f)
                lineTo(179f, 500f)
                lineTo(320f, 575f)
                lineTo(320f, 400f)
                lineTo(260f, 400f)
                quadTo(210f, 400f, 175f, 365f)
                quadTo(140f, 330f, 140f, 280f)
                quadTo(140f, 230f, 175f, 195f)
                quadTo(210f, 160f, 260f, 160f)
                quadTo(276f, 160f, 291f, 164f)
                quadTo(306f, 168f, 320f, 176f)
                lineTo(320f, 80f)
                lineTo(380f, 80f)
                lineTo(380f, 176f)
                quadTo(394.24f, 168f, 408.98f, 164f)
                quadTo(423.73f, 160f, 440f, 160f)
                quadTo(490f, 160f, 525f, 195f)
                quadTo(560f, 230f, 560f, 280f)
                quadTo(560f, 330f, 525f, 365f)
                quadTo(490f, 400f, 440f, 400f)
                lineTo(380f, 400f)
                lineTo(380f, 675f)
                lineTo(236f, 598f)
                lineTo(411f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 500f)
                lineTo(460f, 500f)
                lineTo(460f, 440f)
                lineTo(800f, 440f)
                lineTo(800f, 880f)
                close()
            }
        }.build()
        return _Reminder!!
    }

@Suppress("ObjectPropertyName")
private var _Reminder: ImageVector? = null
