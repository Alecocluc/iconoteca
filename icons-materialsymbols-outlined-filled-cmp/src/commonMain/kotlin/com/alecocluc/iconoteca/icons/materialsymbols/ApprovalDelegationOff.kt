package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ApprovalDelegationOff: ImageVector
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
                moveTo(890f, 891f)
                lineTo(848f, 933f)
                lineTo(39f, 124f)
                lineTo(81f, 82f)
                lineTo(890f, 891f)
                close()
                moveTo(295f, 823f)
                lineTo(295f, 486f)
                lineTo(378f, 486f)
                quadTo(383f, 486f, 388.5f, 487f)
                quadTo(394f, 488f, 399f, 490f)
                lineTo(544f, 545f)
                lineTo(678f, 679f)
                lineTo(615f, 679f)
                quadTo(592f, 679f, 569.5f, 675.5f)
                quadTo(547f, 672f, 525f, 665f)
                lineTo(452f, 641f)
                lineTo(442f, 669f)
                lineTo(517f, 695f)
                quadTo(543f, 704f, 571f, 706.5f)
                quadTo(599f, 709f, 627f, 709f)
                lineTo(708f, 709f)
                lineTo(839f, 840f)
                lineTo(607f, 912f)
                lineTo(295f, 823f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 486f)
                lineTo(234f, 486f)
                lineTo(234f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _ApprovalDelegationOff!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalDelegationOff: ImageVector? = null
