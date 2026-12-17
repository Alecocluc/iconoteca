package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextAlignDistributed24: ImageVector
    get() {
        if (_TextAlignDistributed24 != null) {
            return _TextAlignDistributed24!!
        }
        _TextAlignDistributed24 = ImageVector.Builder(
            name = "TextAlignDistributed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-0.29f, 0.3f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5.41f)
                lineToRelative(0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(2f, -2f)
                close()
                moveTo(18.58f, 19f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(0.3f, 0.3f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(15.59f)
                close()
                moveTo(3f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _TextAlignDistributed24!!
    }

@Suppress("ObjectPropertyName")
private var _TextAlignDistributed24: ImageVector? = null
