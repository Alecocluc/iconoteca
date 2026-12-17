package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentDecreaseRtl9024: ImageVector
    get() {
        if (_TextIndentDecreaseRtl9024 != null) {
            return _TextIndentDecreaseRtl9024!!
        }
        _TextIndentDecreaseRtl9024 = ImageVector.Builder(
            name = "TextIndentDecreaseRtl9024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8.62f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, -0.12f)
                verticalLineTo(6.38f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -0.88f)
                close()
                moveToRelative(-6f, -2f)
                verticalLineToRelative(11.62f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, -0.12f)
                verticalLineTo(3.38f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0.12f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8.62f)
                arcTo(1f, 1f, 0f, false, false, 8f, 15f)
                verticalLineTo(6.38f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -0.88f)
                close()
                moveToRelative(2.21f, 14.11f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, -1.32f)
                lineTo(12f, 19.6f)
                lineToRelative(1.3f, -1.3f)
                lineToRelative(0.09f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 1.5f)
                lineToRelative(-2f, 2f)
                lineToRelative(-0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, -0.08f)
                lineToRelative(-2f, -2f)
                lineToRelative(-0.08f, -0.1f)
                close()
            }
        }.build()
        return _TextIndentDecreaseRtl9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentDecreaseRtl9024: ImageVector? = null
