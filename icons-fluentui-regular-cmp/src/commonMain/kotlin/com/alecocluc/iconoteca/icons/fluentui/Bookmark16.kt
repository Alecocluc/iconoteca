package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bookmark16: ImageVector
    get() {
        if (_Bookmark16 != null) {
            return _Bookmark16!!
        }
        _Bookmark16 = ImageVector.Builder(
            name = "Bookmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.78f, 13.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(4.01f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                lineTo(11f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.42f)
                lineTo(8f, 11.1f)
                lineToRelative(-4.22f, 2.82f)
                close()
                moveTo(12f, 4f)
                verticalLineToRelative(-0.12f)
                arcTo(1f, 1f, 0f, false, false, 11f, 3f)
                lineToRelative(-6f, 0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8.56f)
                lineToRelative(3.72f, -2.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                lineTo(12f, 12.57f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _Bookmark16!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark16: ImageVector? = null
