package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Communication16: ImageVector
    get() {
        if (_Communication16 != null) {
            return _Communication16!!
        }
        _Communication16 = ImageVector.Builder(
            name = "Communication16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(6f, 6f, 0f, false, false, -4.25f, 10.24f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                arcTo(6f, 6f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.47f, 5.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, 0.71f)
                arcTo(4.49f, 4.49f, 0f, false, true, 8f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.18f, 7.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 5.5f)
                close()
                moveTo(8f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(7f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Communication16!!
    }

@Suppress("ObjectPropertyName")
private var _Communication16: ImageVector? = null
