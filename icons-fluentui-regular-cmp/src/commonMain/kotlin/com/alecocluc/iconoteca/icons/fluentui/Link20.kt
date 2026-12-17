package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link20: ImageVector
    get() {
        if (_Link20 != null) {
            return _Link20!!
        }
        _Link20 = ImageVector.Builder(
            name = "Link20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.2f, 6f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -0.22f, -8f)
                horizontalLineTo(8f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 0.22f, 8f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 0.2f, -6f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(14f)
                close()
                moveTo(6f, 9.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(14f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Link20!!
    }

@Suppress("ObjectPropertyName")
private var _Link20: ImageVector? = null
