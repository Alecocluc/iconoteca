package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Storage24: ImageVector
    get() {
        if (_Storage24 != null) {
            return _Storage24!!
        }
        _Storage24 = ImageVector.Builder(
            name = "Storage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.82f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -2.82f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -2.82f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -3f)
                horizontalLineTo(19f)
                horizontalLineTo(5f)
                close()
                moveToRelative(13f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _Storage24!!
    }

@Suppress("ObjectPropertyName")
private var _Storage24: ImageVector? = null
