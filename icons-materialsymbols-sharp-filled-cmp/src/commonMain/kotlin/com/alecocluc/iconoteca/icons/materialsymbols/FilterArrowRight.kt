package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FilterArrowRight: ImageVector
    get() {
        if (_FilterArrowRight != null) {
            return _FilterArrowRight!!
        }
        _FilterArrowRight = ImageVector.Builder(
            name = "FilterArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 800f)
                lineTo(368f, 518f)
                lineTo(89f, 160f)
                lineTo(790f, 160f)
                lineTo(511f, 518f)
                lineTo(511f, 800f)
                lineTo(368f, 800f)
                close()
                moveTo(770f, 754f)
                lineTo(728f, 712f)
                lineTo(805f, 635f)
                lineTo(616f, 635f)
                lineTo(616f, 575f)
                lineTo(805f, 575f)
                lineTo(728f, 498f)
                lineTo(770f, 455f)
                lineTo(920f, 605f)
                lineTo(770f, 754f)
                close()
                moveTo(439f, 512f)
                lineTo(666f, 220f)
                lineTo(212f, 220f)
                lineTo(439f, 512f)
                close()
            }
        }.build()
        return _FilterArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _FilterArrowRight: ImageVector? = null
