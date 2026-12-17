package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileHandLeft: ImageVector
    get() {
        if (_MobileHandLeft != null) {
            return _MobileHandLeft!!
        }
        _MobileHandLeft = ImageVector.Builder(
            name = "MobileHandLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 880f)
                lineTo(641f, 638f)
                lineTo(593f, 587f)
                quadTo(572f, 565f, 543f, 559f)
                quadTo(514f, 553f, 486f, 564f)
                lineTo(382f, 606f)
                lineTo(382f, 260f)
                lineTo(282f, 260f)
                lineTo(282f, 140f)
                quadTo(282f, 115f, 299.5f, 97.5f)
                quadTo(317f, 80f, 342f, 80f)
                lineTo(740f, 80f)
                quadTo(765f, 80f, 782.5f, 97.5f)
                quadTo(800f, 115f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(438f, 880f)
                close()
                moveTo(280f, 880f)
                quadTo(230f, 880f, 195f, 845f)
                quadTo(160f, 810f, 160f, 760f)
                lineTo(160f, 440f)
                quadTo(160f, 389f, 195.5f, 354.5f)
                quadTo(231f, 320f, 282f, 320f)
                lineTo(322f, 320f)
                lineTo(322f, 696f)
                lineTo(508f, 620f)
                quadTo(519f, 615f, 530.5f, 618f)
                quadTo(542f, 621f, 550f, 629f)
                lineTo(561f, 640f)
                lineTo(381f, 855f)
                quadTo(370f, 868f, 355f, 874f)
                quadTo(340f, 880f, 323f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(562.5f, 271.5f)
                quadTo(571f, 263f, 571f, 250f)
                quadTo(571f, 237f, 562.5f, 228.5f)
                quadTo(554f, 220f, 541f, 220f)
                quadTo(528f, 220f, 519.5f, 228.5f)
                quadTo(511f, 237f, 511f, 250f)
                quadTo(511f, 263f, 519.5f, 271.5f)
                quadTo(528f, 280f, 541f, 280f)
                quadTo(554f, 280f, 562.5f, 271.5f)
                close()
            }
        }.build()
        return _MobileHandLeft!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHandLeft: ImageVector? = null
