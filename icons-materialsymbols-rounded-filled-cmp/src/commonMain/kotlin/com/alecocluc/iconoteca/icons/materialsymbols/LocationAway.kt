package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocationAway: ImageVector
    get() {
        if (_LocationAway != null) {
            return _LocationAway!!
        }
        _LocationAway = ImageVector.Builder(
            name = "LocationAway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 840f)
                lineTo(140f, 840f)
                quadTo(115f, 840f, 97.5f, 822.5f)
                quadTo(80f, 805f, 80f, 780f)
                lineTo(80f, 390f)
                quadTo(80f, 376f, 86.5f, 363f)
                quadTo(93f, 350f, 104f, 342f)
                lineTo(364f, 147f)
                quadTo(372f, 141f, 381f, 138f)
                quadTo(390f, 135f, 400f, 135f)
                quadTo(410f, 135f, 419f, 138f)
                quadTo(428f, 141f, 436f, 147f)
                lineTo(612f, 279f)
                quadTo(620f, 284f, 617f, 292.5f)
                quadTo(614f, 301f, 605f, 303f)
                quadTo(560f, 312f, 525.5f, 340f)
                quadTo(491f, 368f, 474f, 410f)
                quadTo(457f, 452f, 460.5f, 495.5f)
                quadTo(464f, 539f, 488f, 577f)
                quadTo(494f, 586f, 491.5f, 595.5f)
                quadTo(489f, 605f, 479f, 609f)
                quadTo(430f, 627f, 401f, 647.5f)
                quadTo(372f, 668f, 358f, 694f)
                quadTo(349f, 710f, 344.5f, 728f)
                quadTo(340f, 746f, 340f, 764f)
                lineTo(340f, 810f)
                quadTo(340f, 823f, 331.5f, 831.5f)
                quadTo(323f, 840f, 310f, 840f)
                close()
                moveTo(640f, 640f)
                quadTo(694f, 640f, 744.5f, 654f)
                quadTo(795f, 668f, 841f, 695f)
                quadTo(859f, 706f, 869.5f, 724.5f)
                quadTo(880f, 743f, 880f, 764f)
                lineTo(880f, 780f)
                quadTo(880f, 805f, 862.5f, 822.5f)
                quadTo(845f, 840f, 820f, 840f)
                lineTo(460f, 840f)
                quadTo(435f, 840f, 417.5f, 822.5f)
                quadTo(400f, 805f, 400f, 780f)
                lineTo(400f, 764f)
                quadTo(400f, 743f, 410.5f, 724.5f)
                quadTo(421f, 706f, 439f, 695f)
                quadTo(485f, 668f, 535.5f, 654f)
                quadTo(586f, 640f, 640f, 640f)
                close()
                moveTo(555f, 565f)
                quadTo(520f, 530f, 520f, 480f)
                quadTo(520f, 430f, 555f, 395f)
                quadTo(590f, 360f, 640f, 360f)
                quadTo(690f, 360f, 725f, 395f)
                quadTo(760f, 430f, 760f, 480f)
                quadTo(760f, 530f, 725f, 565f)
                quadTo(690f, 600f, 640f, 600f)
                quadTo(590f, 600f, 555f, 565f)
                close()
            }
        }.build()
        return _LocationAway!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAway: ImageVector? = null
