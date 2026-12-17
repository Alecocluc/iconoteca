package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ApprovalDelegationOff: ImageVector
    get() {
        if (_ApprovalDelegationOff != null) {
            return _ApprovalDelegationOff!!
        }
        _ApprovalDelegationOff = ImageVector.Builder(
            name = "ApprovalDelegationOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 429f)
                lineTo(406f, 265f)
                lineTo(449f, 222f)
                lineTo(570f, 344f)
                lineTo(804f, 111f)
                lineTo(846f, 152f)
                lineTo(570f, 429f)
                close()
                moveTo(295f, 760f)
                lineTo(602f, 850f)
                lineTo(790f, 791f)
                lineTo(724f, 725f)
                lineTo(589f, 725f)
                quadTo(573f, 725f, 557.5f, 722.5f)
                quadTo(542f, 720f, 527f, 715f)
                lineTo(431f, 686f)
                lineTo(450f, 625f)
                lineTo(544f, 657f)
                quadTo(555f, 661f, 566.5f, 663.5f)
                quadTo(578f, 666f, 589f, 666f)
                lineTo(665f, 666f)
                lineTo(609f, 610f)
                lineTo(379f, 522f)
                lineTo(295f, 522f)
                lineTo(295f, 760f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 462f)
                lineTo(378f, 462f)
                quadTo(383f, 462f, 388.5f, 463f)
                quadTo(394f, 464f, 399f, 466f)
                lineTo(505f, 506f)
                lineTo(840f, 840f)
                lineTo(607f, 912f)
                lineTo(295f, 823f)
                lineTo(295f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(234f, 820f)
                lineTo(234f, 522f)
                lineTo(140f, 522f)
                lineTo(140f, 820f)
                close()
                moveTo(890f, 891f)
                lineTo(848f, 933f)
                lineTo(39f, 124f)
                lineTo(81f, 82f)
                lineTo(890f, 891f)
                close()
            }
        }.build()
        return _ApprovalDelegationOff!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalDelegationOff: ImageVector? = null
