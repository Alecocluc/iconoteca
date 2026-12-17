package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextIndentIncreaseRtl24: ImageVector
    get() {
        if (_TextIndentIncreaseRtl24 != null) {
            return _TextIndentIncreaseRtl24!!
        }
        _TextIndentIncreaseRtl24 = ImageVector.Builder(
            name = "TextIndentIncreaseRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 8f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(6.5f)
                horizontalLineTo(15f)
                close()
                moveToRelative(6.7f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.09f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.5f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineTo(20.4f, 12f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                close()
                moveTo(15f, 13f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3.5f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(6.5f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _TextIndentIncreaseRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndentIncreaseRtl24: ImageVector? = null
