package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberOne: ImageVector
    get() {
        if (_NumberOne != null) {
            return _NumberOne!!
        }
        _NumberOne = ImageVector.Builder(
            name = "NumberOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(69.19f)
                lineToRelative(-21.83f, 13.1f)
                arcTo(12f, 12f, 0f, false, true, 89.83f, 61.71f)
                lineToRelative(40f, -24f)
                arcTo(12f, 12f, 0f, false, true, 148f, 48f)
                close()
            }
        }.build()
        return _NumberOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberOne: ImageVector? = null
