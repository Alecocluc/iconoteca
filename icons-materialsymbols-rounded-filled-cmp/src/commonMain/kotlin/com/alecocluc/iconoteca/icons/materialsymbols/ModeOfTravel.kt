package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ModeOfTravel: ImageVector
    get() {
        if (_ModeOfTravel != null) {
            return _ModeOfTravel!!
        }
        _ModeOfTravel = ImageVector.Builder(
            name = "ModeOfTravel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 392f)
                quadTo(160f, 255f, 257f, 167.5f)
                quadTo(354f, 80f, 479f, 80f)
                quadTo(612f, 80f, 706f, 174f)
                quadTo(800f, 268f, 800f, 432f)
                lineTo(873f, 359f)
                quadTo(882f, 350f, 894f, 350f)
                quadTo(906f, 350f, 915f, 359f)
                quadTo(924f, 368f, 924f, 380f)
                quadTo(924f, 392f, 915f, 401f)
                lineTo(791f, 525f)
                quadTo(782f, 534f, 770f, 534f)
                quadTo(758f, 534f, 749f, 525f)
                lineTo(625f, 401f)
                quadTo(616f, 392f, 616f, 380f)
                quadTo(616f, 368f, 625f, 359f)
                quadTo(634f, 350f, 646f, 350f)
                quadTo(658f, 350f, 667f, 359f)
                lineTo(740f, 432f)
                quadTo(740f, 300f, 667f, 220f)
                quadTo(594f, 140f, 479f, 140f)
                quadTo(371f, 140f, 295.5f, 213.5f)
                quadTo(220f, 287f, 220f, 393f)
                quadTo(220f, 481f, 282f, 578.5f)
                quadTo(344f, 676f, 479f, 801f)
                quadTo(499f, 782f, 522f, 759.5f)
                quadTo(545f, 737f, 562f, 720f)
                quadTo(556f, 709f, 552.5f, 697.5f)
                quadTo(549f, 686f, 549f, 673f)
                quadTo(549f, 636f, 575.5f, 609.5f)
                quadTo(602f, 583f, 639f, 583f)
                quadTo(676f, 583f, 702f, 609.5f)
                quadTo(728f, 636f, 728f, 673f)
                quadTo(728f, 710f, 702f, 736.5f)
                quadTo(676f, 763f, 639f, 763f)
                quadTo(631f, 763f, 623.5f, 761f)
                quadTo(616f, 759f, 609f, 757f)
                quadTo(587f, 780f, 565.5f, 801f)
                quadTo(544f, 822f, 520f, 844f)
                quadTo(512f, 852f, 501.5f, 856f)
                quadTo(491f, 860f, 480f, 860f)
                quadTo(469f, 860f, 458f, 856f)
                quadTo(447f, 852f, 438f, 844f)
                quadTo(293f, 713f, 226.5f, 604f)
                quadTo(160f, 495f, 160f, 392f)
                close()
            }
        }.build()
        return _ModeOfTravel!!
    }

@Suppress("ObjectPropertyName")
private var _ModeOfTravel: ImageVector? = null
