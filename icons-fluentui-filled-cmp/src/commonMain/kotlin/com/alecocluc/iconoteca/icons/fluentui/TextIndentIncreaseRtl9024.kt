package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentIncreaseRtl9024: ImageVector
    get() {
        if (_TextIndentIncreaseRtl9024 != null) {
            return _TextIndentIncreaseRtl9024!!
        }
        _TextIndentIncreaseRtl9024 = ImageVector.Builder(
            name = "TextIndentIncreaseRtl9024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 15f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(6.5f)
                verticalLineTo(15f)
                close()
                moveToRelative(-6.7f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.09f, -1.31f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.5f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(12f, 20.4f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                close()
                moveTo(11f, 15f)
                verticalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(3.5f)
                verticalLineTo(15f)
                close()
                moveToRelative(-5f, 0f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(6.5f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _TextIndentIncreaseRtl9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentIncreaseRtl9024: ImageVector? = null
