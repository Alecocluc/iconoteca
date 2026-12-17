package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkMultiple16: ImageVector
    get() {
        if (_LinkMultiple16 != null) {
            return _LinkMultiple16!!
        }
        _LinkMultiple16 = ImageVector.Builder(
            name = "LinkMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 3f)
                horizontalLineTo(4.3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 9.67f)
                arcToRelative(4.57f, 4.57f, 0f, false, true, 0.1f, -1.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(4.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.16f, 5f)
                horizontalLineToRelative(-1f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 1f)
                lineToRelative(1f, -0.01f)
                horizontalLineToRelative(0.2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12f, 6.5f)
                close()
                moveToRelative(2f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.1f, -2.07f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, 0.1f, -1.1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.7f, 13f)
                lineToRelative(-0.2f, 0.01f)
                horizontalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.2f, -7f)
                horizontalLineToRelative(1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.16f, 5f)
                horizontalLineToRelative(4.16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 9.5f)
                close()
            }
        }.build()
        return _LinkMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple16: ImageVector? = null
