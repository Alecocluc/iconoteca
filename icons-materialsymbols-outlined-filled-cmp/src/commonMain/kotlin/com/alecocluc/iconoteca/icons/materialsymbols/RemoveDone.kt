package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RemoveDone: ImageVector
    get() {
        if (_RemoveDone != null) {
            return _RemoveDone!!
        }
        _RemoveDone = ImageVector.Builder(
            name = "RemoveDone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(856f, 872f)
                lineTo(581f, 596f)
                lineTo(467f, 710f)
                lineTo(243f, 486f)
                lineTo(286f, 443f)
                lineTo(467f, 624f)
                lineTo(538f, 553f)
                lineTo(108f, 124f)
                lineTo(151f, 81f)
                lineTo(899f, 829f)
                lineTo(856f, 872f)
                close()
                moveTo(297f, 710f)
                lineTo(73f, 486f)
                lineTo(116f, 443f)
                lineTo(297f, 624f)
                lineTo(340f, 667f)
                lineTo(297f, 710f)
                close()
                moveTo(666f, 511f)
                lineTo(623f, 468f)
                lineTo(851f, 240f)
                lineTo(894f, 283f)
                lineTo(666f, 511f)
                close()
                moveTo(581f, 426f)
                lineTo(538f, 383f)
                lineTo(681f, 240f)
                lineTo(724f, 283f)
                lineTo(581f, 426f)
                close()
            }
        }.build()
        return _RemoveDone!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveDone: ImageVector? = null
