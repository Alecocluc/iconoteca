package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shifts32: ImageVector
    get() {
        if (_Shifts32 != null) {
            return _Shifts32!!
        }
        _Shifts32 = ImageVector.Builder(
            name = "Shifts32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(9f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineTo(9f)
                close()
                moveTo(6f, 9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Shifts32!!
    }

@Suppress("ObjectPropertyName")
private var _Shifts32: ImageVector? = null
