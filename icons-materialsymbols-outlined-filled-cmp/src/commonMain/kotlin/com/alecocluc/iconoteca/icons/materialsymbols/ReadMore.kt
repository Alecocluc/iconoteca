package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ReadMore: ImageVector
    get() {
        if (_ReadMore != null) {
            return _ReadMore!!
        }
        _ReadMore = ImageVector.Builder(
            name = "ReadMore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 684f)
                lineTo(246f, 642f)
                lineTo(377f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(377f, 450f)
                lineTo(246f, 318f)
                lineTo(288f, 276f)
                lineTo(492f, 480f)
                lineTo(288f, 684f)
                close()
                moveTo(540f, 650f)
                lineTo(540f, 590f)
                lineTo(880f, 590f)
                lineTo(880f, 650f)
                lineTo(540f, 650f)
                close()
                moveTo(540f, 370f)
                lineTo(540f, 310f)
                lineTo(880f, 310f)
                lineTo(880f, 370f)
                lineTo(540f, 370f)
                close()
                moveTo(660f, 510f)
                lineTo(660f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(660f, 510f)
                close()
            }
        }.build()
        return _ReadMore!!
    }

@Suppress("ObjectPropertyName")
private var _ReadMore: ImageVector? = null
