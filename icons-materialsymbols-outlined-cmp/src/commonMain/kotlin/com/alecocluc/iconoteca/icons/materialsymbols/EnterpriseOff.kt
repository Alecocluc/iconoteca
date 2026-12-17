package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EnterpriseOff: ImageVector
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
                moveTo(845f, 938f)
                lineTo(746.73f, 840f)
                lineTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(233f, 240f)
                lineTo(293f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                lineTo(688f, 780f)
                lineTo(59f, 152f)
                lineTo(102f, 109f)
                lineTo(888f, 896f)
                lineTo(845f, 938f)
                close()
                moveTo(880f, 777f)
                lineTo(820f, 717f)
                lineTo(820f, 300f)
                lineTo(402f, 300f)
                lineTo(320f, 217f)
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
                lineTo(880f, 777f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(611f, 508f)
                close()
                moveTo(448f, 540f)
                close()
            }
        }.build()
        return _EnterpriseOff!!
    }

@Suppress("ObjectPropertyName")
private var _EnterpriseOff: ImageVector? = null
