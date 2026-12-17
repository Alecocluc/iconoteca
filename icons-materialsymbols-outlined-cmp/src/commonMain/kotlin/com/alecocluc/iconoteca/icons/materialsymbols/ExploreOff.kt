package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ExploreOff: ImageVector
    get() {
        if (_ExploreOff != null) {
            return _ExploreOff!!
        }
        _ExploreOff = ImageVector.Builder(
            name = "ExploreOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(656f, 304f)
                lineTo(593f, 507f)
                lineTo(453f, 367f)
                lineTo(656f, 304f)
                close()
                moveTo(813f, 899f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(804f, 718f)
                lineTo(761f, 675f)
                quadTo(789f, 633f, 804.5f, 584f)
                quadTo(820f, 535f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(425f, 140f, 376f, 155.5f)
                quadTo(327f, 171f, 285f, 199f)
                lineTo(242f, 156f)
                quadTo(292f, 120f, 352f, 100f)
                quadTo(412f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 548f, 860f, 608f)
                quadTo(840f, 668f, 804f, 718f)
                close()
                moveTo(523f, 437f)
                close()
                moveTo(437f, 523f)
                close()
                moveTo(480f, 820f)
                quadTo(535f, 820f, 584f, 804.5f)
                quadTo(633f, 789f, 675f, 761f)
                lineTo(508f, 594f)
                lineTo(303f, 657f)
                lineTo(366f, 452f)
                lineTo(199f, 285f)
                quadTo(171f, 327f, 155.5f, 376f)
                quadTo(140f, 425f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                close()
            }
        }.build()
        return _ExploreOff!!
    }

@Suppress("ObjectPropertyName")
private var _ExploreOff: ImageVector? = null
