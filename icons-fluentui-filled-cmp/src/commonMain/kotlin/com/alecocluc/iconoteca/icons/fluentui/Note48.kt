package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Note48: ImageVector
    get() {
        if (_Note48 != null) {
            return _Note48!!
        }
        _Note48 = ImageVector.Builder(
            name = "Note48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineTo(26f)
                verticalLineToRelative(-9.75f)
                curveTo(26f, 28.8f, 28.8f, 26f, 32.25f, 26f)
                horizontalLineTo(42f)
                verticalLineTo(12.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveToRelative(29.2f, 22.5f)
                horizontalLineToRelative(-9.2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(9.2f)
                curveToRelative(0.68f, -0.31f, 1.3f, -0.74f, 1.85f, -1.28f)
                lineToRelative(9.82f, -9.82f)
                curveToRelative(0.54f, -0.54f, 0.97f, -1.17f, 1.28f, -1.85f)
                close()
            }
        }.build()
        return _Note48!!
    }

@Suppress("ObjectPropertyName")
private var _Note48: ImageVector? = null
