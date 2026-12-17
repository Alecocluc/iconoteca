package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.History28: ImageVector
    get() {
        if (_History28 != null) {
            return _History28!!
        }
        _History28 = ImageVector.Builder(
            name = "History28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                curveToRelative(-2.14f, 0f, -4.11f, 0.75f, -5.66f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1.01f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1.51f)
                arcToRelative(11f, 11f, 0f, true, true, -3.95f, 7.39f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0.2f)
                arcTo(9f, 9f, 0f, true, false, 14f, 5f)
                close()
                moveToRelative(1f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _History28!!
    }

@Suppress("ObjectPropertyName")
private var _History28: ImageVector? = null
