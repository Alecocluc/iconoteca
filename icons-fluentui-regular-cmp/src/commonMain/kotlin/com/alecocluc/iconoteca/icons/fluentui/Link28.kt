package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link28: ImageVector
    get() {
        if (_Link28 != null) {
            return _Link28!!
        }
        _Link28 = ImageVector.Builder(
            name = "Link28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -0.21f, 9f)
                horizontalLineTo(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, -0.22f, -12f)
                horizontalLineTo(11f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0.22f, 12f)
                horizontalLineTo(17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(20f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0.21f, -9f)
                horizontalLineTo(17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(20f)
                close()
                moveTo(8f, 13.25f)
                horizontalLineToRelative(12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(20f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Link28!!
    }

@Suppress("ObjectPropertyName")
private var _Link28: ImageVector? = null
