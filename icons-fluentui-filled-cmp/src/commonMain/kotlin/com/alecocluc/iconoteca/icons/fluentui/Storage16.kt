package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Storage16: ImageVector
    get() {
        if (_Storage16 != null) {
            return _Storage16!!
        }
        _Storage16 = ImageVector.Builder(
            name = "Storage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 6.5f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 11f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 8.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(10f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(2f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _Storage16!!
    }

@Suppress("ObjectPropertyName")
private var _Storage16: ImageVector? = null
