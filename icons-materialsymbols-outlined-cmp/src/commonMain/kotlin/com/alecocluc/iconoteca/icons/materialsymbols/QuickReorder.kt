package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.QuickReorder: ImageVector
    get() {
        if (_QuickReorder != null) {
            return _QuickReorder!!
        }
        _QuickReorder = ImageVector.Builder(
            name = "QuickReorder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 740f)
                lineTo(239f, 740f)
                lineTo(239f, 639f)
                lineTo(80f, 639f)
                lineTo(80f, 579f)
                lineTo(239f, 579f)
                lineTo(239f, 478f)
                lineTo(126f, 478f)
                lineTo(126f, 418f)
                lineTo(239f, 418f)
                lineTo(239f, 288f)
                lineTo(161f, 105f)
                lineTo(216f, 80f)
                lineTo(302f, 282f)
                lineTo(814f, 282f)
                lineTo(734f, 105f)
                lineTo(789f, 80f)
                lineTo(880f, 282f)
                lineTo(880f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(473f, 508f)
                lineTo(647f, 508f)
                quadTo(659.75f, 508f, 668.38f, 499.32f)
                quadTo(677f, 490.65f, 677f, 477.82f)
                quadTo(677f, 465f, 668.38f, 456.5f)
                quadTo(659.75f, 448f, 647f, 448f)
                lineTo(473f, 448f)
                quadTo(460.25f, 448f, 451.63f, 456.68f)
                quadTo(443f, 465.35f, 443f, 478.18f)
                quadTo(443f, 491f, 451.63f, 499.5f)
                quadTo(460.25f, 508f, 473f, 508f)
                close()
                moveTo(299f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 342f)
                lineTo(299f, 342f)
                lineTo(299f, 740f)
                close()
                moveTo(299f, 740f)
                lineTo(299f, 342f)
                lineTo(299f, 740f)
                close()
            }
        }.build()
        return _QuickReorder!!
    }

@Suppress("ObjectPropertyName")
private var _QuickReorder: ImageVector? = null
