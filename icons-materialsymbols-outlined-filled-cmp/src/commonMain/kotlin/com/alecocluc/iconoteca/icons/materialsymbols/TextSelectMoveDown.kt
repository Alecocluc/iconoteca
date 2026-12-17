package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextSelectMoveDown: ImageVector
    get() {
        if (_TextSelectMoveDown != null) {
            return _TextSelectMoveDown!!
        }
        _TextSelectMoveDown = ImageVector.Builder(
            name = "TextSelectMoveDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 180f)
                lineTo(130f, 120f)
                lineTo(830f, 120f)
                lineTo(830f, 180f)
                lineTo(130f, 180f)
                close()
                moveTo(480f, 666f)
                lineTo(334f, 520f)
                lineTo(376f, 478f)
                lineTo(450f, 551f)
                lineTo(450f, 290f)
                lineTo(510f, 290f)
                lineTo(510f, 551f)
                lineTo(584f, 478f)
                lineTo(626f, 520f)
                lineTo(480f, 666f)
                close()
                moveTo(130f, 840f)
                lineTo(130f, 780f)
                lineTo(830f, 780f)
                lineTo(830f, 840f)
                lineTo(130f, 840f)
                close()
            }
        }.build()
        return _TextSelectMoveDown!!
    }

@Suppress("ObjectPropertyName")
private var _TextSelectMoveDown: ImageVector? = null
