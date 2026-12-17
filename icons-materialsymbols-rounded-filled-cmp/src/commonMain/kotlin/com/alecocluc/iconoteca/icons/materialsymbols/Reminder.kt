package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Reminder: ImageVector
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
                quadTo(320f, 255f, 302.5f, 237.5f)
                quadTo(285f, 220f, 260f, 220f)
                quadTo(235f, 220f, 217.5f, 237.5f)
                quadTo(200f, 255f, 200f, 280f)
                quadTo(200f, 305f, 217.5f, 322.5f)
                quadTo(235f, 340f, 260f, 340f)
                close()
                moveTo(440f, 340f)
                quadTo(465f, 340f, 482.5f, 322.5f)
                quadTo(500f, 305f, 500f, 280f)
                quadTo(500f, 255f, 482.5f, 237.5f)
                quadTo(465f, 220f, 440f, 220f)
                quadTo(415f, 220f, 397.5f, 237.5f)
                quadTo(380f, 255f, 380f, 280f)
                lineTo(380f, 340f)
                lineTo(440f, 340f)
                close()
                moveTo(380f, 440f)
                lineTo(680f, 440f)
                quadTo(730f, 440f, 765f, 475f)
                quadTo(800f, 510f, 800f, 560f)
                lineTo(800f, 730f)
                quadTo(800f, 793f, 756.5f, 836.5f)
                quadTo(713f, 880f, 650f, 880f)
                lineTo(445f, 880f)
                quadTo(416f, 880f, 389f, 868f)
                quadTo(362f, 856f, 344f, 833f)
                lineTo(143f, 577f)
                quadTo(136f, 568f, 136f, 557f)
                quadTo(136f, 546f, 144f, 538f)
                lineTo(148f, 534f)
                quadTo(162f, 519f, 182.5f, 515.5f)
                quadTo(203f, 512f, 221f, 522f)
                lineTo(320f, 575f)
                lineTo(320f, 400f)
                lineTo(260f, 400f)
                quadTo(210f, 400f, 175f, 365f)
                quadTo(140f, 330f, 140f, 280f)
                quadTo(140f, 230f, 175f, 195f)
                quadTo(210f, 160f, 260f, 160f)
                quadTo(276f, 160f, 291f, 164f)
                quadTo(306f, 168f, 320f, 176f)
                lineTo(320f, 110f)
                quadTo(320f, 97f, 328.5f, 88.5f)
                quadTo(337f, 80f, 350f, 80f)
                quadTo(363f, 80f, 371.5f, 88.5f)
                quadTo(380f, 97f, 380f, 110f)
                lineTo(380f, 176f)
                quadTo(394f, 168f, 409f, 164f)
                quadTo(424f, 160f, 440f, 160f)
                quadTo(490f, 160f, 525f, 195f)
                quadTo(560f, 230f, 560f, 280f)
                quadTo(560f, 330f, 525f, 365f)
                quadTo(490f, 400f, 440f, 400f)
                lineTo(380f, 400f)
                lineTo(380f, 440f)
                close()
            }
        }.build()
        return _Reminder!!
    }

@Suppress("ObjectPropertyName")
private var _Reminder: ImageVector? = null
