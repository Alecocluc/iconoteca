package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleRight32: ImageVector
    get() {
        if (_TriangleRight32 != null) {
            return _TriangleRight32!!
        }
        _TriangleRight32 = ImageVector.Builder(
            name = "TriangleRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.32f, 13.15f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 5.7f)
                lineTo(7.82f, 29.59f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 26.74f)
                verticalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 7.82f, 2.4f)
                lineToRelative(19.5f, 10.75f)
                close()
                moveToRelative(-0.97f, 3.94f)
                curveToRelative(0.86f, -0.47f, 0.86f, -1.71f, 0f, -2.19f)
                lineTo(6.85f, 4.16f)
                arcTo(1.25f, 1.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.94f, 1.02f, 1.55f, 1.85f, 1.09f)
                lineToRelative(19.5f, -10.75f)
                close()
            }
        }.build()
        return _TriangleRight32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight32: ImageVector? = null
