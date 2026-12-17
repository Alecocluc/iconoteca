package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal324: ImageVector
    get() {
        if (_LineHorizontal324 != null) {
            return _LineHorizontal324!!
        }
        _LineHorizontal324 = ImageVector.Builder(
            name = "LineHorizontal324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LineHorizontal324!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal324: ImageVector? = null
