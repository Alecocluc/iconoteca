package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InactiveOrder: ImageVector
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
                quadTo(825.83f, 500.14f, 810.92f, 495.57f)
                quadTo(796f, 491f, 780f, 488f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 779f)
                lineTo(490f, 779f)
                quadTo(492.88f, 797.17f, 498.94f, 813.59f)
                quadTo(505f, 830f, 513f, 846f)
                lineTo(480f, 879f)
                lineTo(420f, 819f)
                lineTo(360f, 879f)
                lineTo(300f, 819f)
                lineTo(240f, 879f)
                lineTo(180f, 819f)
                lineTo(120f, 879f)
                close()
                moveTo(240f, 680f)
                lineTo(492.27f, 680f)
                quadTo(496f, 664f, 500.5f, 649f)
                quadTo(505f, 634f, 513f, 620f)
                lineTo(240f, 620f)
                lineTo(240f, 680f)
                close()
                moveTo(240f, 510f)
                lineTo(624f, 510f)
                quadTo(646f, 499f, 670f, 492.5f)
                quadTo(694f, 486f, 720f, 484f)
                lineTo(720f, 450f)
                lineTo(240f, 450f)
                lineTo(240f, 510f)
                close()
                moveTo(180f, 779f)
                lineTo(180f, 180f)
                lineTo(180f, 779f)
                close()
            }
        }.build()
        return _InactiveOrder!!
    }

@Suppress("ObjectPropertyName")
private var _InactiveOrder: ImageVector? = null
