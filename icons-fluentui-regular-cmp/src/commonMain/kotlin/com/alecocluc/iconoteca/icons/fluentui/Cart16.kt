package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cart16: ImageVector
    get() {
        if (_Cart16 != null) {
            return _Cart16!!
        }
        _Cart16 = ImageVector.Builder(
            name = "Cart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.36f)
                lineTo(4.8f, 8.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.25f, 10f)
                horizontalLineToRelative(4.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.4f, -0.94f)
                lineToRelative(1.47f, -3.69f)
                arcTo(1f, 1f, 0f, false, false, 12.76f, 4f)
                horizontalLineTo(4.45f)
                lineToRelative(-0.26f, -0.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2.75f, 2f)
                horizontalLineTo(2.5f)
                close()
                moveToRelative(3.27f, 6.64f)
                lineTo(4.73f, 5f)
                horizontalLineToRelative(8.03f)
                lineTo(11.3f, 8.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.31f)
                horizontalLineTo(6.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.36f)
                close()
                moveTo(6.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(4f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _Cart16!!
    }

@Suppress("ObjectPropertyName")
private var _Cart16: ImageVector? = null
