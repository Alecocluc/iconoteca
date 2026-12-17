package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileCancel: ImageVector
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
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileCancel!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCancel: ImageVector? = null
