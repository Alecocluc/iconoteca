package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pipeline32: ImageVector
    get() {
        if (_Pipeline32 != null) {
            return _Pipeline32!!
        }
        _Pipeline32 = ImageVector.Builder(
            name = "Pipeline32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(24f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(-2f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Pipeline32!!
    }

@Suppress("ObjectPropertyName")
private var _Pipeline32: ImageVector? = null
