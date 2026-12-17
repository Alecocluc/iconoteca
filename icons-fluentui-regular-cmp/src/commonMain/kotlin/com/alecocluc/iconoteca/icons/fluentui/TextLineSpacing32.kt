package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextLineSpacing32: ImageVector
    get() {
        if (_TextLineSpacing32 != null) {
            return _TextLineSpacing32!!
        }
        _TextLineSpacing32 = ImageVector.Builder(
            name = "TextLineSpacing32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(6.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(1.3f, 1.3f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-11f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(5f, -9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(5.37f, -11.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1.34f, 0.07f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineTo(26f, 6.4f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(3f, -3f)
                lineToRelative(0.07f, -0.07f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _TextLineSpacing32!!
    }

@Suppress("ObjectPropertyName")
private var _TextLineSpacing32: ImageVector? = null
