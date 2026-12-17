package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleDown12: ImageVector
    get() {
        if (_TriangleDown12 != null) {
            return _TriangleDown12!!
        }
        _TriangleDown12 = ImageVector.Builder(
            name = "TriangleDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.21f, 10.54f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.58f, 0f)
                lineToRelative(4.09f, -7.17f)
                arcTo(0.92f, 0.92f, 0f, false, false, 10.09f, 2f)
                horizontalLineTo(1.91f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, -0.79f, 1.37f)
                lineToRelative(4.1f, 7.17f)
                close()
            }
        }.build()
        return _TriangleDown12!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown12: ImageVector? = null
