package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MyLocation16: ImageVector
    get() {
        if (_MyLocation16 != null) {
            return _MyLocation16!!
        }
        _MyLocation16 = ImageVector.Builder(
            name = "MyLocation16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0.5f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.52f)
                arcTo(5f, 5f, 0f, false, false, 3.02f, 7.5f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.52f)
                arcToRelative(5f, 5f, 0f, false, false, 4.48f, 4.48f)
                verticalLineToRelative(1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.52f)
                arcToRelative(5f, 5f, 0f, false, false, 4.48f, -4.48f)
                horizontalLineToRelative(1.52f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-1.52f)
                arcTo(5f, 5f, 0f, false, false, 8.5f, 3.02f)
                verticalLineTo(1.5f)
                close()
                moveTo(8f, 12f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _MyLocation16!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation16: ImageVector? = null
