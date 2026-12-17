package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentDecreaseRtl24: ImageVector
    get() {
        if (_TextIndentDecreaseRtl24 != null) {
            return _TextIndentDecreaseRtl24!!
        }
        _TextIndentDecreaseRtl24 = ImageVector.Builder(
            name = "TextIndentDecreaseRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8.62f)
                arcTo(1f, 1f, 0f, false, false, 15f, 6f)
                horizontalLineTo(6.38f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, 1f)
                close()
                moveToRelative(-2f, 6f)
                horizontalLineToRelative(11.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                horizontalLineTo(3.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                close()
                moveToRelative(2f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                horizontalLineTo(6.38f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, 1f)
                close()
                moveToRelative(14.11f, -2.21f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, -1.5f)
                lineTo(19.6f, 12f)
                lineToRelative(-1.3f, -1.3f)
                lineToRelative(-0.08f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, -1.32f)
                lineToRelative(2f, 2f)
                lineToRelative(0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, 1.32f)
                lineToRelative(-2f, 2f)
                lineToRelative(-0.1f, 0.08f)
                close()
            }
        }.build()
        return _TextIndentDecreaseRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentDecreaseRtl24: ImageVector? = null
