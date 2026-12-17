package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MyLocation20: ImageVector
    get() {
        if (_MyLocation20 != null) {
            return _MyLocation20!!
        }
        _MyLocation20 = ImageVector.Builder(
            name = "MyLocation20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 13f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(0.5f, -10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.52f)
                arcTo(6f, 6f, 0f, false, false, 4.02f, 9.5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.52f)
                arcToRelative(6f, 6f, 0f, false, false, 5.48f, 5.48f)
                verticalLineToRelative(1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.52f)
                arcToRelative(6f, 6f, 0f, false, false, 5.48f, -5.48f)
                horizontalLineToRelative(1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.52f)
                arcToRelative(6f, 6f, 0f, false, false, -5.48f, -5.48f)
                verticalLineTo(2.5f)
                close()
                moveTo(10f, 15f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
            }
        }.build()
        return _MyLocation20!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation20: ImageVector? = null
