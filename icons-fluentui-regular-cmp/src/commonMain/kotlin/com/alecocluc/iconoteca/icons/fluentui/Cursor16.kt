package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cursor16: ImageVector
    get() {
        if (_Cursor16 != null) {
            return _Cursor16!!
        }
        _Cursor16 = ImageVector.Builder(
            name = "Cursor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.8f)
                lineToRelative(8f, 6f)
                arcTo(1f, 1f, 0f, false, true, 13f, 10f)
                horizontalLineTo(9.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, 0.4f)
                lineTo(5.8f, 13.6f)
                arcTo(1f, 1f, 0f, false, true, 4f, 13f)
                verticalLineTo(3f)
                close()
                moveToRelative(9f, 6f)
                lineTo(5f, 3f)
                verticalLineToRelative(10f)
                lineToRelative(2.47f, -3.22f)
                arcTo(2f, 2f, 0f, false, true, 9.05f, 9f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _Cursor16!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor16: ImageVector? = null
