package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowImport16: ImageVector
    get() {
        if (_ArrowImport16 != null) {
            return _ArrowImport16!!
        }
        _ArrowImport16 = ImageVector.Builder(
            name = "ArrowImport16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12.5f)
                verticalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.09f)
                verticalLineToRelative(9.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-0.09f)
                close()
                moveTo(1f, 8.09f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineToRelative(8.89f)
                lineTo(7.6f, 4.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.64f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(3.53f, 3.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-3.53f, 3.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.77f, -0.64f)
                lineToRelative(0.06f, -0.07f)
                lineTo(10.3f, 8.5f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.41f)
                verticalLineTo(8f)
                verticalLineToRelative(0.09f)
                close()
            }
        }.build()
        return _ArrowImport16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowImport16: ImageVector? = null
