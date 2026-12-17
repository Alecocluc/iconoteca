package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileLayout: ImageVector
    get() {
        if (_MobileLayout != null) {
            return _MobileLayout!!
        }
        _MobileLayout = ImageVector.Builder(
            name = "MobileLayout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 612f)
                lineTo(432f, 612f)
                lineTo(432f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(532f, 840f)
                lineTo(532f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 840f)
                lineTo(532f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(372f, 780f)
                lineTo(372f, 672f)
                lineTo(100f, 672f)
                lineTo(100f, 780f)
                close()
                moveTo(592f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 180f)
                lineTo(592f, 180f)
                lineTo(592f, 780f)
                close()
                moveTo(726.18f, 720f)
                quadTo(739f, 720f, 747.5f, 711f)
                quadTo(756f, 702f, 756f, 689.5f)
                quadTo(756f, 677f, 747.32f, 668.5f)
                quadTo(738.65f, 660f, 725.82f, 660f)
                quadTo(713f, 660f, 704.5f, 668.62f)
                quadTo(696f, 677.25f, 696f, 690f)
                quadTo(696f, 702f, 704.68f, 711f)
                quadTo(713.35f, 720f, 726.18f, 720f)
                close()
                moveTo(40f, 512f)
                lineTo(40f, 120f)
                lineTo(432f, 120f)
                lineTo(432f, 512f)
                lineTo(40f, 512f)
                close()
                moveTo(282.5f, 300f)
                quadTo(295f, 300f, 303.5f, 291.37f)
                quadTo(312f, 282.75f, 312f, 270f)
                quadTo(312f, 258f, 303.38f, 249f)
                quadTo(294.75f, 240f, 282f, 240f)
                quadTo(270f, 240f, 261f, 249f)
                quadTo(252f, 258f, 252f, 270.5f)
                quadTo(252f, 283f, 261f, 291.5f)
                quadTo(270f, 300f, 282.5f, 300f)
                close()
                moveTo(100f, 444f)
                lineTo(183f, 333f)
                lineTo(274f, 454f)
                lineTo(372f, 454f)
                lineTo(372f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 444f)
                close()
                moveTo(236f, 726f)
                close()
                moveTo(726f, 480f)
                close()
                moveTo(236f, 317f)
                close()
            }
        }.build()
        return _MobileLayout!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLayout: ImageVector? = null
