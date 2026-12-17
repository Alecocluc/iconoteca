package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileCancel: ImageVector
    get() {
        if (_MobileCancel != null) {
            return _MobileCancel!!
        }
        _MobileCancel = ImageVector.Builder(
            name = "MobileCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(368f, 634f)
                lineTo(480f, 522f)
                lineTo(592f, 634f)
                lineTo(634f, 592f)
                lineTo(522f, 480f)
                lineTo(634f, 368f)
                lineTo(592f, 326f)
                lineTo(480f, 438f)
                lineTo(368f, 326f)
                lineTo(326f, 368f)
                lineTo(438f, 480f)
                lineTo(326f, 592f)
                lineTo(368f, 634f)
                close()
            }
        }.build()
        return _MobileCancel!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCancel: ImageVector? = null
