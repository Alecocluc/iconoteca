package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RecentPatient: ImageVector
    get() {
        if (_RecentPatient != null) {
            return _RecentPatient!!
        }
        _RecentPatient = ImageVector.Builder(
            name = "RecentPatient",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(501f, 540f, 521.5f, 541.5f)
                quadTo(542f, 543f, 563f, 547f)
                quadTo(574f, 549f, 582f, 558f)
                quadTo(590f, 567f, 590f, 579f)
                lineTo(590f, 770f)
                quadTo(590f, 783f, 581.5f, 791.5f)
                quadTo(573f, 800f, 560f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(372f, 437f)
                quadTo(330f, 395f, 330f, 329f)
                quadTo(330f, 263f, 372f, 221f)
                quadTo(414f, 179f, 480f, 179f)
                quadTo(546f, 179f, 588f, 221f)
                quadTo(630f, 263f, 630f, 329f)
                quadTo(630f, 395f, 588f, 437f)
                quadTo(546f, 479f, 480f, 479f)
                quadTo(414f, 479f, 372f, 437f)
                close()
                moveTo(730f, 750f)
                lineTo(680f, 750f)
                quadTo(667f, 750f, 658.5f, 741.5f)
                quadTo(650f, 733f, 650f, 720f)
                lineTo(650f, 560f)
                quadTo(650f, 547f, 658.5f, 538.5f)
                quadTo(667f, 530f, 680f, 530f)
                lineTo(827f, 530f)
                quadTo(840f, 530f, 846.5f, 541f)
                quadTo(853f, 552f, 848f, 563f)
                lineTo(784f, 690f)
                lineTo(824f, 690f)
                quadTo(837f, 690f, 844f, 701.5f)
                quadTo(851f, 713f, 844f, 724f)
                lineTo(744f, 898f)
                quadTo(741f, 903f, 735.5f, 901.5f)
                quadTo(730f, 900f, 730f, 894f)
                lineTo(730f, 750f)
                close()
            }
        }.build()
        return _RecentPatient!!
    }

@Suppress("ObjectPropertyName")
private var _RecentPatient: ImageVector? = null
