package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeartCheck: ImageVector
    get() {
        if (_HeartCheck != null) {
            return _HeartCheck!!
        }
        _HeartCheck = ImageVector.Builder(
            name = "HeartCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 840f)
                lineTo(321f, 733f)
                quadTo(243f, 662f, 189f, 608.5f)
                quadTo(135f, 555f, 102f, 510f)
                quadTo(69f, 465f, 54.5f, 424f)
                quadTo(40f, 383f, 40f, 337f)
                quadTo(40f, 247f, 100.5f, 183.5f)
                quadTo(161f, 120f, 250f, 120f)
                quadTo(307f, 120f, 355.5f, 147f)
                quadTo(404f, 174f, 440f, 225f)
                quadTo(482f, 171f, 529f, 145.5f)
                quadTo(576f, 120f, 630f, 120f)
                quadTo(706f, 120f, 763.5f, 172f)
                quadTo(821f, 224f, 835f, 292f)
                quadTo(816f, 285f, 800f, 282.5f)
                quadTo(784f, 280f, 766f, 280f)
                quadTo(661f, 280f, 590.5f, 350f)
                quadTo(520f, 420f, 520f, 520f)
                quadTo(520f, 571f, 541f, 618f)
                quadTo(562f, 665f, 600f, 698f)
                quadTo(574f, 721f, 542f, 749f)
                quadTo(510f, 777f, 481f, 803f)
                lineTo(440f, 840f)
                close()
                moveTo(718f, 633f)
                lineTo(619f, 534f)
                lineTo(661f, 492f)
                lineTo(718f, 548f)
                lineTo(859f, 407f)
                lineTo(901f, 449f)
                lineTo(718f, 633f)
                close()
            }
        }.build()
        return _HeartCheck!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCheck: ImageVector? = null
