package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bookmark32: ImageVector
    get() {
        if (_Bookmark32 != null) {
            return _Bookmark32!!
        }
        _Bookmark32 = ImageVector.Builder(
            name = "Bookmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7.2f)
                arcTo(4.2f, 4.2f, 0f, false, true, 10.2f, 3f)
                horizontalLineToRelative(11.6f)
                arcTo(4.2f, 4.2f, 0f, false, true, 26f, 7.2f)
                verticalLineTo(28f)
                arcToRelative(1f, 1f, 0f, false, true, -1.59f, 0.81f)
                lineTo(16f, 22.73f)
                lineToRelative(-8.41f, 6.08f)
                arcTo(1f, 1f, 0f, false, true, 6f, 28f)
                verticalLineTo(7.2f)
                close()
                moveTo(10.2f, 5f)
                arcTo(2.2f, 2.2f, 0f, false, false, 8f, 7.2f)
                verticalLineToRelative(18.84f)
                lineToRelative(7.41f, -5.35f)
                arcToRelative(1f, 1f, 0f, false, true, 1.18f, 0f)
                lineTo(24f, 26.04f)
                verticalLineTo(7.2f)
                arcTo(2.2f, 2.2f, 0f, false, false, 21.8f, 5f)
                horizontalLineTo(10.2f)
                close()
            }
        }.build()
        return _Bookmark32!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark32: ImageVector? = null
