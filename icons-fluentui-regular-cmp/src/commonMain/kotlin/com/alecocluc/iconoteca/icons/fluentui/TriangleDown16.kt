package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleDown16: ImageVector
    get() {
        if (_TriangleDown16 != null) {
            return _TriangleDown16!!
        }
        _TriangleDown16 = ImageVector.Builder(
            name = "TriangleDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.31f, 14.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.63f, 0f)
                lineToRelative(-5.5f, -10f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2.5f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.31f, 2.22f)
                lineToRelative(-5.5f, 10f)
                close()
                moveToRelative(-1.75f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0f)
                lineToRelative(5.5f, -10f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.74f)
                lineToRelative(5.5f, 10f)
                close()
            }
        }.build()
        return _TriangleDown16!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown16: ImageVector? = null
