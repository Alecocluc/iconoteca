package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleDown32: ImageVector
    get() {
        if (_TriangleDown32 != null) {
            return _TriangleDown32!!
        }
        _TriangleDown32 = ImageVector.Builder(
            name = "TriangleDown32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.84f, 27.32f)
                lineTo(29.6f, 7.82f)
                arcTo(3.25f, 3.25f, 0f, false, false, 26.75f, 3f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.84f, 4.82f)
                lineToRelative(10.74f, 19.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.7f, 0f)
                close()
                moveToRelative(-3.94f, -0.97f)
                lineTo(4.16f, 6.85f)
                arcTo(1.25f, 1.25f, 0f, false, true, 5.26f, 5f)
                horizontalLineToRelative(21.49f)
                curveToRelative(0.95f, 0f, 1.55f, 1.02f, 1.1f, 1.86f)
                lineToRelative(-10.76f, 19.5f)
                curveToRelative(-0.47f, 0.86f, -1.71f, 0.86f, -2.19f, 0f)
                close()
            }
        }.build()
        return _TriangleDown32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown32: ImageVector? = null
