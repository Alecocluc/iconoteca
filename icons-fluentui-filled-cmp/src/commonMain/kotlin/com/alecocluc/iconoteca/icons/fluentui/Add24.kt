package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Add24: ImageVector
    get() {
        if (_Add24 != null) {
            return _Add24!!
        }
        _Add24 = ImageVector.Builder(
            name = "Add24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.88f, 3f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(11f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(13f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(12f)
                horizontalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _Add24!!
    }

@Suppress("ObjectPropertyName")
private var _Add24: ImageVector? = null
