package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LabelImportant: ImageVector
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
                moveTo(608f, 800f)
                lineTo(140f, 800f)
                quadTo(121f, 800f, 113.5f, 783.5f)
                quadTo(106f, 767f, 117f, 752f)
                lineTo(323f, 480f)
                lineTo(117f, 208f)
                quadTo(106f, 193f, 113.5f, 176.5f)
                quadTo(121f, 160f, 140f, 160f)
                lineTo(607f, 160f)
                quadTo(621f, 160f, 634f, 166.5f)
                quadTo(647f, 173f, 655f, 184f)
                lineTo(852f, 444f)
                quadTo(864f, 460f, 864.5f, 480f)
                quadTo(865f, 500f, 853f, 516f)
                lineTo(656f, 776f)
                quadTo(648f, 787f, 635f, 793.5f)
                quadTo(622f, 800f, 608f, 800f)
                close()
            }
        }.build()
        return _LabelImportant!!
    }

@Suppress("ObjectPropertyName")
private var _LabelImportant: ImageVector? = null
