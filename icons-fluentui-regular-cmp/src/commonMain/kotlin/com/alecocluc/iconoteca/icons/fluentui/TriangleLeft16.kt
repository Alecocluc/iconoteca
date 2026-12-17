package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleLeft16: ImageVector
    get() {
        if (_TriangleLeft16 != null) {
            return _TriangleLeft16!!
        }
        _TriangleLeft16 = ImageVector.Builder(
            name = "TriangleLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.78f, 9.31f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.63f)
                lineToRelative(10f, -5.5f)
                curveToRelative(1f, -0.54f, 2.22f, 0.18f, 2.22f, 1.32f)
                verticalLineToRelative(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.22f, 1.31f)
                lineToRelative(-10f, -5.5f)
                close()
                moveToRelative(0.48f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.88f)
                lineToRelative(10f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.44f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, -0.44f)
                lineToRelative(-10f, 5.5f)
                close()
            }
        }.build()
        return _TriangleLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft16: ImageVector? = null
