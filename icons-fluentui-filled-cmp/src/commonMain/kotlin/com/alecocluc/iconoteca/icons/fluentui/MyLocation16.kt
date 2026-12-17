package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MyLocation16: ImageVector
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
                moveToRelative(0.75f, -8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.3f)
                arcToRelative(5f, 5f, 0f, false, false, -4.2f, 4.2f)
                horizontalLineToRelative(-1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.3f)
                arcToRelative(5f, 5f, 0f, false, false, 4.2f, 4.2f)
                verticalLineToRelative(1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.3f)
                arcToRelative(5f, 5f, 0f, false, false, 4.2f, -4.2f)
                horizontalLineToRelative(1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.3f)
                arcToRelative(5f, 5f, 0f, false, false, -4.2f, -4.2f)
                verticalLineToRelative(-1.3f)
                close()
                moveTo(8f, 11.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
            }
        }.build()
        return _MyLocation16!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation16: ImageVector? = null
