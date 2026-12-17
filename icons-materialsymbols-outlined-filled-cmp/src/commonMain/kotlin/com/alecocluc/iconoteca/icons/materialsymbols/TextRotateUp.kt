package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotateUp: ImageVector
    get() {
        if (_TextRotateUp != null) {
            return _TextRotateUp!!
        }
        _TextRotateUp = ImageVector.Builder(
            name = "TextRotateUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(764f, 800f)
                lineTo(704f, 800f)
                lineTo(704f, 234f)
                lineTo(652f, 286f)
                lineTo(610f, 244f)
                lineTo(734f, 120f)
                lineTo(860f, 244f)
                lineTo(816f, 286f)
                lineTo(764f, 234f)
                lineTo(764f, 800f)
                close()
                moveTo(560f, 677f)
                lineTo(120f, 513f)
                lineTo(120f, 447f)
                lineTo(560f, 283f)
                lineTo(560f, 338f)
                lineTo(452f, 377f)
                lineTo(452f, 583f)
                lineTo(560f, 622f)
                lineTo(560f, 677f)
                close()
                moveTo(405f, 566f)
                lineTo(405f, 394f)
                lineTo(172f, 478f)
                lineTo(172f, 482f)
                lineTo(405f, 566f)
                close()
            }
        }.build()
        return _TextRotateUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateUp: ImageVector? = null
