package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomOut16: ImageVector
    get() {
        if (_ZoomOut16 != null) {
            return _ZoomOut16!!
        }
        _ZoomOut16 = ImageVector.Builder(
            name = "ZoomOut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-2f, -5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.23f, 9.02f)
                lineToRelative(3.12f, 3.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-3.13f, -3.12f)
                arcTo(5.5f, 5.5f, 0f, true, true, 6.5f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _ZoomOut16!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOut16: ImageVector? = null
