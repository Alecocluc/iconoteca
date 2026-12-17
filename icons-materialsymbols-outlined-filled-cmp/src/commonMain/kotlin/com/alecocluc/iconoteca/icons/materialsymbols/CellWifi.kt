package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CellWifi: ImageVector
    get() {
        if (_CellWifi != null) {
            return _CellWifi!!
        }
        _CellWifi = ImageVector.Builder(
            name = "CellWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(880f, 240f)
                lineTo(880f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(727f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 385f)
                lineTo(727f, 478f)
                lineTo(727f, 820f)
                close()
                moveTo(442f, 474f)
                quadTo(417f, 474f, 401f, 457.5f)
                quadTo(385f, 441f, 385f, 417f)
                quadTo(385f, 392f, 401f, 376f)
                quadTo(417f, 360f, 442f, 360f)
                quadTo(466f, 360f, 482.5f, 376f)
                quadTo(499f, 392f, 499f, 417f)
                quadTo(499f, 441f, 482.5f, 457.5f)
                quadTo(466f, 474f, 442f, 474f)
                close()
                moveTo(294f, 372f)
                lineTo(252f, 330f)
                quadTo(286f, 289f, 335.5f, 264.5f)
                quadTo(385f, 240f, 442f, 240f)
                quadTo(499f, 240f, 548.5f, 264.5f)
                quadTo(598f, 289f, 632f, 330f)
                lineTo(590f, 372f)
                quadTo(562f, 341f, 525f, 320.5f)
                quadTo(488f, 300f, 442f, 300f)
                quadTo(396f, 300f, 359f, 320.5f)
                quadTo(322f, 341f, 294f, 372f)
                close()
                moveTo(206f, 284f)
                lineTo(164f, 242f)
                quadTo(215f, 185f, 289.5f, 152.5f)
                quadTo(364f, 120f, 442f, 120f)
                quadTo(520f, 120f, 594.5f, 152.5f)
                quadTo(669f, 185f, 720f, 242f)
                lineTo(678f, 284f)
                quadTo(631f, 235f, 570f, 207.5f)
                quadTo(509f, 180f, 442f, 180f)
                quadTo(375f, 180f, 314f, 207.5f)
                quadTo(253f, 235f, 206f, 284f)
                close()
            }
        }.build()
        return _CellWifi!!
    }

@Suppress("ObjectPropertyName")
private var _CellWifi: ImageVector? = null
