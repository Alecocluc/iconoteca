package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ManageSearch: ImageVector
    get() {
        if (_ManageSearch != null) {
            return _ManageSearch!!
        }
        _ManageSearch = ImageVector.Builder(
            name = "ManageSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 700f)
                lineTo(480f, 700f)
                lineTo(480f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(80f, 550f)
                lineTo(80f, 490f)
                lineTo(280f, 490f)
                lineTo(280f, 550f)
                lineTo(80f, 550f)
                close()
                moveTo(80f, 340f)
                lineTo(80f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                lineTo(80f, 340f)
                close()
                moveTo(838f, 760f)
                lineTo(678f, 600f)
                quadTo(652f, 620f, 622f, 630f)
                quadTo(592f, 640f, 560f, 640f)
                quadTo(477f, 640f, 418.5f, 581.5f)
                quadTo(360f, 523f, 360f, 440f)
                quadTo(360f, 357f, 418.5f, 298.5f)
                quadTo(477f, 240f, 560f, 240f)
                quadTo(643f, 240f, 701.5f, 298.5f)
                quadTo(760f, 357f, 760f, 440f)
                quadTo(760f, 472f, 750f, 502f)
                quadTo(740f, 532f, 720f, 558f)
                lineTo(880f, 718f)
                lineTo(838f, 760f)
                close()
                moveTo(559.76f, 580f)
                quadTo(618f, 580f, 659f, 539.24f)
                quadTo(700f, 498.47f, 700f, 440.24f)
                quadTo(700f, 382f, 659.24f, 341f)
                quadTo(618.47f, 300f, 560.24f, 300f)
                quadTo(502f, 300f, 461f, 340.76f)
                quadTo(420f, 381.53f, 420f, 439.76f)
                quadTo(420f, 498f, 460.76f, 539f)
                quadTo(501.53f, 580f, 559.76f, 580f)
                close()
            }
        }.build()
        return _ManageSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ManageSearch: ImageVector? = null
