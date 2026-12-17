package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextAlignDistributedVertical24: ImageVector
    get() {
        if (_TextAlignDistributedVertical24 != null) {
            return _TextAlignDistributedVertical24!!
        }
        _TextAlignDistributedVertical24 = ImageVector.Builder(
            name = "TextAlignDistributedVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.41f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-0.3f, -0.3f)
                close()
                moveTo(5f, 18.6f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.42f)
                lineToRelative(-0.3f, 0.3f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(15.59f)
                close()
                moveTo(13f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _TextAlignDistributedVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _TextAlignDistributedVertical24: ImageVector? = null
