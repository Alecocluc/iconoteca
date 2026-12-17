package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OrderPlay: ImageVector
    get() {
        if (_OrderPlay != null) {
            return _OrderPlay!!
        }
        _OrderPlay = ImageVector.Builder(
            name = "OrderPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(682f, 822f)
                lineTo(828f, 731f)
                lineTo(682f, 640f)
                lineTo(682f, 822f)
                close()
                moveTo(240f, 340f)
                lineTo(720f, 340f)
                lineTo(720f, 280f)
                lineTo(240f, 280f)
                lineTo(240f, 340f)
                close()
                moveTo(733f, 919f)
                quadTo(655f, 919f, 600f, 863.5f)
                quadTo(545f, 808f, 545f, 732f)
                quadTo(545f, 654f, 600f, 598.5f)
                quadTo(655f, 543f, 733f, 543f)
                quadTo(810f, 543f, 865.5f, 598.5f)
                quadTo(921f, 654f, 921f, 732f)
                quadTo(921f, 808f, 865.5f, 863.5f)
                quadTo(810f, 919f, 733f, 919f)
                close()
                moveTo(120f, 879f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 507f)
                quadTo(815f, 496f, 788.5f, 490f)
                quadTo(762f, 484f, 735f, 484f)
                lineTo(735f, 450f)
                lineTo(240f, 450f)
                lineTo(240f, 510f)
                lineTo(624f, 510f)
                quadTo(588f, 528f, 559.5f, 556.5f)
                quadTo(531f, 585f, 513f, 620f)
                lineTo(240f, 620f)
                lineTo(240f, 680f)
                lineTo(492f, 680f)
                quadTo(489f, 693f, 487.5f, 706f)
                quadTo(486f, 719f, 486f, 733f)
                quadTo(486f, 762f, 492.5f, 791f)
                quadTo(499f, 820f, 513f, 846f)
                lineTo(480f, 879f)
                lineTo(420f, 819f)
                lineTo(360f, 879f)
                lineTo(300f, 819f)
                lineTo(240f, 879f)
                lineTo(180f, 819f)
                lineTo(120f, 879f)
                close()
            }
        }.build()
        return _OrderPlay!!
    }

@Suppress("ObjectPropertyName")
private var _OrderPlay: ImageVector? = null
