package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EllipsisH: ImageVector
    get() {
        if (_EllipsisH != null) {
            return _EllipsisH!!
        }
        _EllipsisH = ImageVector.Builder(
            name = "EllipsisH",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveToRelative(224f, -56f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
            }
        }.build()
        return _EllipsisH!!
    }

@Suppress("ObjectPropertyName")
private var _EllipsisH: ImageVector? = null
