package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownload24: ImageVector
    get() {
        if (_ArrowDownload24 != null) {
            return _ArrowDownload24!!
        }
        _ArrowDownload24 = ImageVector.Builder(
            name = "ArrowDownload24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(12.09f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(13f, 15.1f)
                verticalLineTo(3f)
                close()
                moveTo(5f, 20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ArrowDownload24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload24: ImageVector? = null
