package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AttachText24: ImageVector
    get() {
        if (_AttachText24 != null) {
            return _AttachText24!!
        }
        _AttachText24 = ImageVector.Builder(
            name = "AttachText24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 4.78f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0.18f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0.12f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, -0.18f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(8f, 14f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(5.62f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(5.62f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineToRelative(5.62f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _AttachText24!!
    }

@Suppress("ObjectPropertyName")
private var _AttachText24: ImageVector? = null
