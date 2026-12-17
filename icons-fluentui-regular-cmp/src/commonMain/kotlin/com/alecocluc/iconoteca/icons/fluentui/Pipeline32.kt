package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pipeline32: ImageVector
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
                moveTo(2f, 9f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(2f, 12f)
                horizontalLineToRelative(16f)
                verticalLineTo(11f)
                horizontalLineTo(8f)
                verticalLineToRelative(10f)
                close()
                moveTo(28f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Pipeline32!!
    }

@Suppress("ObjectPropertyName")
private var _Pipeline32: ImageVector? = null
