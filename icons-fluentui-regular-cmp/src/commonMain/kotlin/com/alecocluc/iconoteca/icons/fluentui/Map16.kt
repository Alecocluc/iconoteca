package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Map16: ImageVector
    get() {
        if (_Map16 != null) {
            return _Map16!!
        }
        _Map16 = ImageVector.Builder(
            name = "Map16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.24f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, -0.03f)
                lineToRelative(4.75f, 2.38f)
                lineToRelative(3.76f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.77f, 0.42f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, 0.42f)
                lineToRelative(-4f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.03f)
                lineToRelative(-4.74f, -2.38f)
                lineToRelative(-3.77f, 2.35f)
                arcTo(0.5f, 0.5f, 0f, false, true, 1f, 13.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.24f, -0.42f)
                lineToRelative(4f, -2.5f)
                close()
                moveTo(6f, 10.69f)
                lineToRelative(4f, 2f)
                verticalLineTo(5.31f)
                lineToRelative(-4f, -2f)
                verticalLineToRelative(7.38f)
                close()
                moveTo(5f, 3.4f)
                lineTo(2f, 5.28f)
                verticalLineToRelative(7.32f)
                lineToRelative(3f, -1.88f)
                verticalLineTo(3.4f)
                close()
                moveToRelative(6f, 1.88f)
                verticalLineToRelative(7.32f)
                lineToRelative(3f, -1.88f)
                verticalLineTo(3.4f)
                lineToRelative(-3f, 1.88f)
                close()
            }
        }.build()
        return _Map16!!
    }

@Suppress("ObjectPropertyName")
private var _Map16: ImageVector? = null
