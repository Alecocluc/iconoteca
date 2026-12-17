package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LabelImportant: ImageVector
    get() {
        if (_LabelImportant != null) {
            return _LabelImportant!!
        }
        _LabelImportant = ImageVector.Builder(
            name = "LabelImportant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(323.23f, 480f)
                lineTo(80f, 160f)
                lineTo(607f, 160f)
                quadTo(621.25f, 160f, 634f, 166.37f)
                quadTo(646.75f, 172.75f, 655f, 184f)
                lineTo(880f, 480f)
                lineTo(656f, 776f)
                quadTo(647.75f, 787.25f, 635f, 793.62f)
                quadTo(622.25f, 800f, 608f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(200f, 740f)
                lineTo(607f, 740f)
                lineTo(805f, 480f)
                lineTo(607f, 220f)
                lineTo(200f, 220f)
                lineTo(398f, 480f)
                lineTo(200f, 740f)
                close()
                moveTo(503f, 480f)
                close()
            }
        }.build()
        return _LabelImportant!!
    }

@Suppress("ObjectPropertyName")
private var _LabelImportant: ImageVector? = null
