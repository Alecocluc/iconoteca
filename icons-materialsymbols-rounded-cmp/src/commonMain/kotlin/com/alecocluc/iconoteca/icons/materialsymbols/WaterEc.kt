package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterEc: ImageVector
    get() {
        if (_WaterEc != null) {
            return _WaterEc!!
        }
        _WaterEc = ImageVector.Builder(
            name = "WaterEc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 550f)
                lineTo(450f, 697f)
                quadTo(450f, 708f, 460.5f, 711.5f)
                quadTo(471f, 715f, 477f, 706f)
                lineTo(606f, 513f)
                quadTo(611f, 505f, 606.5f, 497.5f)
                quadTo(602f, 490f, 593f, 490f)
                lineTo(510f, 490f)
                lineTo(510f, 343f)
                quadTo(510f, 332f, 499.5f, 328.5f)
                quadTo(489f, 325f, 483f, 334f)
                lineTo(354f, 527f)
                quadTo(349f, 535f, 353.5f, 542.5f)
                quadTo(358f, 550f, 367f, 550f)
                lineTo(450f, 550f)
                close()
                moveTo(251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 488f, 189f, 425f)
                quadTo(218f, 362f, 261.5f, 304f)
                quadTo(305f, 246f, 355.5f, 195.5f)
                quadTo(406f, 145f, 450f, 106f)
                quadTo(457f, 100f, 464.5f, 97.5f)
                quadTo(472f, 95f, 480f, 95f)
                quadTo(488f, 95f, 495.5f, 97.5f)
                quadTo(503f, 100f, 510f, 106f)
                quadTo(554f, 145f, 604.5f, 195.5f)
                quadTo(655f, 246f, 698.5f, 304f)
                quadTo(742f, 362f, 771f, 425f)
                quadTo(800f, 488f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                close()
                moveTo(666f, 743.5f)
                quadTo(740f, 667f, 740f, 552f)
                quadTo(740f, 473f, 673.5f, 372.5f)
                quadTo(607f, 272f, 480f, 160f)
                quadTo(353f, 272f, 286.5f, 372.5f)
                quadTo(220f, 473f, 220f, 552f)
                quadTo(220f, 667f, 294f, 743.5f)
                quadTo(368f, 820f, 480f, 820f)
                quadTo(592f, 820f, 666f, 743.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _WaterEc!!
    }

@Suppress("ObjectPropertyName")
private var _WaterEc: ImageVector? = null
