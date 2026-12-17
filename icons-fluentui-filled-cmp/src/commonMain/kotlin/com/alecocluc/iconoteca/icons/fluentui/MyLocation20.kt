package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MyLocation20: ImageVector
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
                moveToRelative(0.75f, -10.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.3f)
                arcToRelative(6f, 6f, 0f, false, false, -5.2f, 5.2f)
                horizontalLineToRelative(-1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.3f)
                arcToRelative(6f, 6f, 0f, false, false, 5.2f, 5.2f)
                verticalLineToRelative(1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.3f)
                arcToRelative(6f, 6f, 0f, false, false, 5.2f, -5.2f)
                horizontalLineToRelative(1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.3f)
                arcToRelative(6f, 6f, 0f, false, false, -5.2f, -5.2f)
                verticalLineToRelative(-1.3f)
                close()
                moveTo(10f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
            }
        }.build()
        return _MyLocation20!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation20: ImageVector? = null
