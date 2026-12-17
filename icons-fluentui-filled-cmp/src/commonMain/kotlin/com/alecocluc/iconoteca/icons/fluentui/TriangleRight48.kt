package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleRight48: ImageVector
    get() {
        if (_TriangleRight48 != null) {
            return _TriangleRight48!!
        }
        _TriangleRight48 = ImageVector.Builder(
            name = "TriangleRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.77f, 20.47f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -0.04f, 7.5f)
                lineTo(11.23f, 43.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 5f, 39.74f)
                verticalLineTo(8.26f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.27f, -3.74f)
                lineToRelative(29.5f, 15.95f)
                close()
            }
        }.build()
        return _TriangleRight48!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight48: ImageVector? = null
