package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Storage28: ImageVector
    get() {
        if (_Storage28 != null) {
            return _Storage28!!
        }
        _Storage28 = ImageVector.Builder(
            name = "Storage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 8f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 11.75f)
                verticalLineToRelative(4.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 20f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 16.25f)
                verticalLineToRelative(-4.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 8f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(13f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(2.75f, 1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
            }
        }.build()
        return _Storage28!!
    }

@Suppress("ObjectPropertyName")
private var _Storage28: ImageVector? = null
