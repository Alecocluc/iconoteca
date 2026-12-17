package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomOut28: ImageVector
    get() {
        if (_ZoomOut28 != null) {
            return _ZoomOut28!!
        }
        _ZoomOut28 = ImageVector.Builder(
            name = "ZoomOut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 7.22f, 15.66f)
                lineToRelative(6.06f, 6.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-6.06f, -6.06f)
                arcTo(9.5f, 9.5f, 0f, true, true, 11.5f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(3.75f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _ZoomOut28!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut28: ImageVector? = null
