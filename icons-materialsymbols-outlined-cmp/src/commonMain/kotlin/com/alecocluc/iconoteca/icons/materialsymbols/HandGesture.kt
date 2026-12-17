package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HandGesture: ImageVector
    get() {
        if (_HandGesture != null) {
            return _HandGesture!!
        }
        _HandGesture = ImageVector.Builder(
            name = "HandGesture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(870f, 181f)
                quadTo(870f, 137f, 845f, 103.5f)
                quadTo(820f, 70f, 779f, 70f)
                lineTo(779f, 20f)
                quadTo(841f, 20f, 880.5f, 68f)
                quadTo(920f, 116f, 920f, 181f)
                lineTo(870f, 181f)
                close()
                moveTo(220f, 920f)
                quadTo(145f, 920f, 92.5f, 867.35f)
                quadTo(40f, 814.7f, 40f, 740f)
                lineTo(90f, 740f)
                quadTo(90f, 794f, 128.07f, 832f)
                quadTo(166.14f, 870f, 220f, 870f)
                lineTo(220f, 920f)
                close()
                moveTo(402f, 920f)
                quadTo(375f, 920f, 350.5f, 907.5f)
                quadTo(326f, 895f, 311f, 872f)
                lineTo(54f, 492f)
                lineTo(74f, 476f)
                quadTo(91f, 461f, 113.5f, 457f)
                quadTo(136f, 453f, 158.07f, 470.19f)
                lineTo(280f, 563f)
                lineTo(280f, 150f)
                quadTo(280f, 137.25f, 288.68f, 128.62f)
                quadTo(297.35f, 120f, 310.18f, 120f)
                quadTo(323f, 120f, 331.5f, 128.62f)
                quadTo(340f, 137.25f, 340f, 150f)
                lineTo(340f, 678f)
                lineTo(166f, 550f)
                lineTo(361f, 838f)
                quadTo(368f, 849f, 378.5f, 854.5f)
                quadTo(389f, 860f, 402f, 860f)
                lineTo(690f, 860f)
                quadTo(728f, 860f, 754f, 834f)
                quadTo(780f, 808f, 780f, 770f)
                lineTo(780f, 190f)
                quadTo(780f, 177.25f, 788.68f, 168.62f)
                quadTo(797.35f, 160f, 810.18f, 160f)
                quadTo(823f, 160f, 831.5f, 168.62f)
                quadTo(840f, 177.25f, 840f, 190f)
                lineTo(840f, 770f)
                quadTo(840f, 833f, 796.5f, 876.5f)
                quadTo(753f, 920f, 690f, 920f)
                lineTo(402f, 920f)
                close()
                moveTo(447f, 480f)
                lineTo(447f, 70f)
                quadTo(447f, 57.25f, 455.68f, 48.62f)
                quadTo(464.35f, 40f, 477.18f, 40f)
                quadTo(490f, 40f, 498.5f, 48.62f)
                quadTo(507f, 57.25f, 507f, 70f)
                lineTo(507f, 480f)
                lineTo(447f, 480f)
                close()
                moveTo(614f, 480f)
                lineTo(614f, 110f)
                quadTo(614f, 97.25f, 622.68f, 88.62f)
                quadTo(631.35f, 80f, 644.18f, 80f)
                quadTo(657f, 80f, 665.5f, 88.62f)
                quadTo(674f, 97.25f, 674f, 110f)
                lineTo(674f, 480f)
                lineTo(614f, 480f)
                close()
                moveTo(473f, 670f)
                close()
            }
        }.build()
        return _HandGesture!!
    }

@Suppress("ObjectPropertyName")
private var _HandGesture: ImageVector? = null
