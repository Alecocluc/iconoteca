package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ThumbDown: ImageVector
    get() {
        if (_ThumbDown != null) {
            return _ThumbDown!!
        }
        _ThumbDown = ImageVector.Builder(
            name = "ThumbDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 120f)
                lineTo(686f, 120f)
                lineTo(686f, 632f)
                lineTo(408f, 920f)
                lineTo(369f, 889f)
                quadTo(363f, 884f, 360f, 875f)
                quadTo(357f, 866f, 357f, 853f)
                lineTo(357f, 843f)
                lineTo(402f, 632f)
                lineTo(103f, 632f)
                quadTo(79f, 632f, 61f, 614f)
                quadTo(43f, 596f, 43f, 572f)
                lineTo(43f, 490.16f)
                quadTo(43f, 483f, 41.5f, 475.5f)
                quadTo(40f, 468f, 43f, 461f)
                lineTo(169f, 171f)
                quadTo(177.88f, 149.75f, 198.59f, 134.87f)
                quadTo(219.31f, 120f, 242f, 120f)
                close()
                moveTo(626f, 180f)
                lineTo(229f, 180f)
                lineTo(103f, 479f)
                lineTo(103f, 572f)
                lineTo(476f, 572f)
                lineTo(423f, 821f)
                lineTo(626f, 607f)
                lineTo(626f, 180f)
                close()
                moveTo(626f, 607f)
                lineTo(626f, 180f)
                lineTo(626f, 607f)
                close()
                moveTo(686f, 632f)
                lineTo(686f, 572f)
                lineTo(819f, 572f)
                lineTo(819f, 180f)
                lineTo(686f, 180f)
                lineTo(686f, 120f)
                lineTo(879f, 120f)
                lineTo(879f, 632f)
                lineTo(686f, 632f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null
