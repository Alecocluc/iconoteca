package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WorkAlert: ImageVector
    get() {
        if (_WorkAlert != null) {
            return _WorkAlert!!
        }
        _WorkAlert = ImageVector.Builder(
            name = "WorkAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 780f)
                lineTo(140f, 758.25f)
                lineTo(140f, 780f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 525f)
                quadTo(866f, 514f, 851.5f, 505f)
                quadTo(837f, 496f, 820f, 488f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                lineTo(474f, 780f)
                quadTo(478f, 796f, 484f, 811f)
                quadTo(490f, 826f, 498f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(584f, 856f)
                quadTo(527f, 799f, 527f, 720f)
                quadTo(527f, 641f, 584f, 584f)
                quadTo(641f, 527f, 720f, 527f)
                quadTo(799f, 527f, 856f, 584f)
                quadTo(913f, 641f, 913f, 720f)
                quadTo(913f, 799f, 856f, 856f)
                quadTo(799f, 913f, 720f, 913f)
                quadTo(641f, 913f, 584f, 856f)
                close()
                moveTo(719.5f, 834f)
                quadTo(729f, 834f, 735.5f, 828f)
                quadTo(742f, 822f, 742f, 812f)
                quadTo(742f, 802f, 735.4f, 796f)
                quadTo(728.8f, 790f, 720f, 790f)
                quadTo(710f, 790f, 704f, 796f)
                quadTo(698f, 802f, 698f, 812f)
                quadTo(698f, 822f, 704f, 828f)
                quadTo(710f, 834f, 719.5f, 834f)
                close()
                moveTo(702f, 749f)
                lineTo(737f, 749f)
                lineTo(737f, 606f)
                lineTo(702f, 606f)
                lineTo(702f, 749f)
                close()
            }
        }.build()
        return _WorkAlert!!
    }

@Suppress("ObjectPropertyName")
private var _WorkAlert: ImageVector? = null
