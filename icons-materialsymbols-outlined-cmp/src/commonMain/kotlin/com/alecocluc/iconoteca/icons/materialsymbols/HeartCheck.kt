package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HeartCheck: ImageVector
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
                moveTo(718f, 633f)
                lineTo(619f, 534f)
                lineTo(661f, 492f)
                lineTo(718f, 548f)
                lineTo(859f, 407f)
                lineTo(901f, 449f)
                lineTo(718f, 633f)
                close()
                moveTo(440f, 463f)
                close()
                moveTo(440f, 839f)
                lineTo(341f, 748f)
                quadTo(254f, 668f, 196.5f, 611f)
                quadTo(139f, 554f, 104f, 508f)
                quadTo(69f, 462f, 54.5f, 421.5f)
                quadTo(40f, 381f, 40f, 335f)
                quadTo(40f, 245f, 100.5f, 182.5f)
                quadTo(161f, 120f, 250f, 120f)
                quadTo(307f, 120f, 355.5f, 146.5f)
                quadTo(404f, 173f, 440f, 224f)
                quadTo(482f, 170f, 529f, 145f)
                quadTo(576f, 120f, 630f, 120f)
                quadTo(711f, 120f, 765.5f, 175f)
                quadTo(820f, 230f, 832f, 308f)
                lineTo(773f, 308f)
                quadTo(764f, 253f, 726.5f, 216.5f)
                quadTo(689f, 180f, 630f, 180f)
                quadTo(579f, 180f, 535f, 211f)
                quadTo(491f, 242f, 464f, 299f)
                lineTo(415f, 299f)
                quadTo(389f, 243f, 345f, 211.5f)
                quadTo(301f, 180f, 250f, 180f)
                quadTo(184f, 180f, 142f, 224.5f)
                quadTo(100f, 269f, 100f, 335f)
                quadTo(100f, 374f, 115.5f, 411f)
                quadTo(131f, 448f, 169.5f, 495f)
                quadTo(208f, 542f, 274f, 605f)
                quadTo(340f, 668f, 440f, 760f)
                quadTo(472f, 731f, 500.5f, 706f)
                quadTo(529f, 681f, 557f, 657f)
                lineTo(563.5f, 663.5f)
                quadTo(570f, 670f, 578f, 677.5f)
                quadTo(586f, 685f, 592.5f, 691.5f)
                lineTo(599f, 698f)
                quadTo(572f, 722f, 543f, 747f)
                quadTo(514f, 772f, 481f, 802f)
                lineTo(440f, 839f)
                close()
            }
        }.build()
        return _HeartCheck!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCheck: ImageVector? = null
