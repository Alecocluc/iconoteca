package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleUp20: ImageVector
    get() {
        if (_TriangleUp20 != null) {
            return _TriangleUp20!!
        }
        _TriangleUp20 = ImageVector.Builder(
            name = "TriangleUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.68f, 2.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.64f, 0f)
                lineToRelative(6.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, 2.2f)
                horizontalLineToRelative(-13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.2f)
                lineToRelative(6.5f, -12f)
                close()
                moveToRelative(1.76f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.88f, 0f)
                lineToRelative(-6.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.74f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, -0.74f)
                lineToRelative(-6.5f, -12f)
                close()
            }
        }.build()
        return _TriangleUp20!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleUp20: ImageVector? = null
