package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flare: ImageVector
    get() {
        if (_Flare != null) {
            return _Flare!!
        }
        _Flare = ImageVector.Builder(
            name = "Flare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(272f, 450f)
                lineTo(272f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(311f, 353f)
                lineTo(231f, 273f)
                lineTo(273f, 231f)
                lineTo(353f, 311f)
                lineTo(311f, 353f)
                close()
                moveTo(450f, 272f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 272f)
                lineTo(450f, 272f)
                close()
                moveTo(649f, 353f)
                lineTo(607f, 311f)
                lineTo(687f, 231f)
                lineTo(729f, 273f)
                lineTo(649f, 353f)
                close()
                moveTo(688f, 510f)
                lineTo(688f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(688f, 510f)
                close()
                moveTo(407.5f, 552.5f)
                quadTo(378f, 523f, 378f, 480f)
                quadTo(378f, 437f, 407.5f, 407.5f)
                quadTo(437f, 378f, 480f, 378f)
                quadTo(523f, 378f, 552.5f, 407.5f)
                quadTo(582f, 437f, 582f, 480f)
                quadTo(582f, 523f, 552.5f, 552.5f)
                quadTo(523f, 582f, 480f, 582f)
                quadTo(437f, 582f, 407.5f, 552.5f)
                close()
                moveTo(692f, 734f)
                lineTo(607f, 649f)
                lineTo(649f, 607f)
                lineTo(734f, 692f)
                lineTo(692f, 734f)
                close()
                moveTo(268f, 734f)
                lineTo(226f, 692f)
                lineTo(311f, 607f)
                lineTo(353f, 649f)
                lineTo(268f, 734f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 688f)
                lineTo(510f, 688f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
            }
        }.build()
        return _Flare!!
    }

@Suppress("ObjectPropertyName")
private var _Flare: ImageVector? = null
