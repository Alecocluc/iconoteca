package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MenuOpen: ImageVector
    get() {
        if (_MenuOpen != null) {
            return _MenuOpen!!
        }
        _MenuOpen = ImageVector.Builder(
            name = "MenuOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 720f)
                quadTo(137.25f, 720f, 128.63f, 711.32f)
                quadTo(120f, 702.65f, 120f, 689.82f)
                quadTo(120f, 677f, 128.63f, 668.5f)
                quadTo(137.25f, 660f, 150f, 660f)
                lineTo(610f, 660f)
                quadTo(622.75f, 660f, 631.38f, 668.68f)
                quadTo(640f, 677.35f, 640f, 690.18f)
                quadTo(640f, 703f, 631.38f, 711.5f)
                quadTo(622.75f, 720f, 610f, 720f)
                lineTo(150f, 720f)
                close()
                moveTo(777f, 646f)
                lineTo(630f, 500f)
                quadTo(621f, 491f, 621f, 479f)
                quadTo(621f, 467f, 630f, 458f)
                lineTo(776f, 312f)
                quadTo(785f, 303f, 797.5f, 303f)
                quadTo(810f, 303f, 819f, 312f)
                quadTo(828f, 321f, 828f, 333.5f)
                quadTo(828f, 346f, 819f, 355f)
                lineTo(695f, 479f)
                lineTo(820f, 604f)
                quadTo(829f, 613f, 829f, 625f)
                quadTo(829f, 637f, 820f, 646f)
                quadTo(811f, 655f, 798.5f, 655f)
                quadTo(786f, 655f, 777f, 646f)
                close()
                moveTo(150f, 508f)
                quadTo(137.25f, 508f, 128.63f, 499.32f)
                quadTo(120f, 490.65f, 120f, 477.82f)
                quadTo(120f, 465f, 128.63f, 456.5f)
                quadTo(137.25f, 448f, 150f, 448f)
                lineTo(490f, 448f)
                quadTo(502.75f, 448f, 511.38f, 456.68f)
                quadTo(520f, 465.35f, 520f, 478.18f)
                quadTo(520f, 491f, 511.38f, 499.5f)
                quadTo(502.75f, 508f, 490f, 508f)
                lineTo(150f, 508f)
                close()
                moveTo(150f, 300f)
                quadTo(137.25f, 300f, 128.63f, 291.32f)
                quadTo(120f, 282.65f, 120f, 269.82f)
                quadTo(120f, 257f, 128.63f, 248.5f)
                quadTo(137.25f, 240f, 150f, 240f)
                lineTo(610f, 240f)
                quadTo(622.75f, 240f, 631.38f, 248.68f)
                quadTo(640f, 257.35f, 640f, 270.18f)
                quadTo(640f, 283f, 631.38f, 291.5f)
                quadTo(622.75f, 300f, 610f, 300f)
                lineTo(150f, 300f)
                close()
            }
        }.build()
        return _MenuOpen!!
    }

@Suppress("ObjectPropertyName")
private var _MenuOpen: ImageVector? = null
