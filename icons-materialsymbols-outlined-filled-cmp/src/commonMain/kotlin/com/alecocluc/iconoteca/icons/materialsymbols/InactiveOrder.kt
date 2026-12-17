package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InactiveOrder: ImageVector
    get() {
        if (_InactiveOrder != null) {
            return _InactiveOrder!!
        }
        _InactiveOrder = ImageVector.Builder(
            name = "InactiveOrder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(663f, 811f)
                lineTo(703f, 811f)
                lineTo(703f, 651f)
                lineTo(663f, 651f)
                lineTo(663f, 811f)
                close()
                moveTo(763f, 811f)
                lineTo(803f, 811f)
                lineTo(803f, 651f)
                lineTo(763f, 651f)
                lineTo(763f, 811f)
                close()
                moveTo(240f, 340f)
                lineTo(720f, 340f)
                lineTo(720f, 280f)
                lineTo(240f, 280f)
                lineTo(240f, 340f)
                close()
                moveTo(732.5f, 919f)
                quadTo(655f, 919f, 600f, 863.5f)
                quadTo(545f, 808f, 545f, 732f)
                quadTo(545f, 653.57f, 599.99f, 598.28f)
                quadTo(654.98f, 543f, 733f, 543f)
                quadTo(810f, 543f, 865.5f, 598.28f)
                quadTo(921f, 653.57f, 921f, 732f)
                quadTo(921f, 808f, 865.5f, 863.5f)
                quadTo(810f, 919f, 732.5f, 919f)
                close()
                moveTo(120f, 879f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 507f)
                quadTo(815f, 496f, 788.48f, 490f)
                quadTo(761.96f, 484f, 735f, 484f)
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
        return _InactiveOrder!!
    }

@Suppress("ObjectPropertyName")
private var _InactiveOrder: ImageVector? = null
