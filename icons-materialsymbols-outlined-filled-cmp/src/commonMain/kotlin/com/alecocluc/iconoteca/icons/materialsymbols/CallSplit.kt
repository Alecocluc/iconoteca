package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallSplit: ImageVector
    get() {
        if (_CallSplit != null) {
            return _CallSplit!!
        }
        _CallSplit = ImageVector.Builder(
            name = "CallSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 800f)
                lineTo(452f, 494f)
                lineTo(220f, 262f)
                lineTo(220f, 385f)
                lineTo(160f, 385f)
                lineTo(160f, 160f)
                lineTo(385f, 160f)
                lineTo(385f, 220f)
                lineTo(263f, 220f)
                lineTo(512f, 469f)
                lineTo(512f, 800f)
                lineTo(452f, 800f)
                close()
                moveTo(565f, 436f)
                lineTo(523f, 394f)
                lineTo(697f, 220f)
                lineTo(575f, 220f)
                lineTo(575f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 385f)
                lineTo(740f, 385f)
                lineTo(740f, 262f)
                lineTo(565f, 436f)
                close()
            }
        }.build()
        return _CallSplit!!
    }

@Suppress("ObjectPropertyName")
private var _CallSplit: ImageVector? = null
