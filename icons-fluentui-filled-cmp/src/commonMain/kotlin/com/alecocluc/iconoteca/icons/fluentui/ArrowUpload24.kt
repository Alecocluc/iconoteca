package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpload24: ImageVector
    get() {
        if (_ArrowUpload24 != null) {
            return _ArrowUpload24!!
        }
        _ArrowUpload24 = ImageVector.Builder(
            name = "ArrowUpload24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(7.2f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineTo(11f, 8.92f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(8.91f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-5f, -5f)
                close()
            }
        }.build()
        return _ArrowUpload24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpload24: ImageVector? = null
