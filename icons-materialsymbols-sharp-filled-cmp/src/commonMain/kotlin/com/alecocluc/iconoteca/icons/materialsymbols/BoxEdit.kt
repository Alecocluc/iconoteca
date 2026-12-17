package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BoxEdit: ImageVector
    get() {
        if (_BoxEdit != null) {
            return _BoxEdit!!
        }
        _BoxEdit = ImageVector.Builder(
            name = "BoxEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 231f)
                lineTo(202f, 120f)
                lineTo(757f, 120f)
                lineTo(840f, 231f)
                lineTo(840f, 354f)
                lineTo(640f, 553f)
                lineTo(640f, 286f)
                lineTo(320f, 286f)
                lineTo(320f, 628f)
                lineTo(480f, 548f)
                lineTo(589f, 603f)
                lineTo(500f, 692f)
                lineTo(500f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(560f, 840f)
                lineTo(560f, 717f)
                lineTo(823f, 455f)
                lineTo(945f, 577f)
                lineTo(683f, 840f)
                lineTo(560f, 840f)
                close()
                moveTo(823f, 616f)
                lineTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(785f, 578f)
                lineTo(823f, 616f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(726f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
            }
        }.build()
        return _BoxEdit!!
    }

@Suppress("ObjectPropertyName")
private var _BoxEdit: ImageVector? = null
