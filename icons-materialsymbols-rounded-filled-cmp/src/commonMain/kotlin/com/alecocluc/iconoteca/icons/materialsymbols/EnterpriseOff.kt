package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EnterpriseOff: ImageVector
    get() {
        if (_EnterpriseOff != null) {
            return _EnterpriseOff!!
        }
        _EnterpriseOff = ImageVector.Builder(
            name = "EnterpriseOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(219f, 240f)
                lineTo(219f, 312f)
                lineTo(80f, 172f)
                quadTo(71f, 163f, 71f, 151f)
                quadTo(71f, 139f, 80f, 130f)
                quadTo(89f, 121f, 101.5f, 121f)
                quadTo(114f, 121f, 123f, 130f)
                lineTo(867f, 875f)
                quadTo(876f, 884f, 875.5f, 896f)
                quadTo(875f, 908f, 866f, 917f)
                quadTo(857f, 926f, 845f, 926f)
                quadTo(833f, 926f, 824f, 917f)
                lineTo(747f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(880f, 300f)
                lineTo(880f, 705f)
                quadTo(880f, 719f, 870.5f, 727f)
                quadTo(861f, 735f, 850f, 735f)
                quadTo(845f, 735f, 839.5f, 733f)
                quadTo(834f, 731f, 829f, 726f)
                lineTo(337f, 235f)
                quadTo(329f, 227f, 324.5f, 215.5f)
                quadTo(320f, 204f, 320f, 192f)
                lineTo(320f, 140f)
                quadTo(320f, 117f, 338.5f, 98.5f)
                quadTo(357f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98.5f)
                quadTo(640f, 117f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(843f, 240f, 861.5f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
            }
        }.build()
        return _EnterpriseOff!!
    }

@Suppress("ObjectPropertyName")
private var _EnterpriseOff: ImageVector? = null
