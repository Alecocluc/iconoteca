package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.History24: ImageVector
    get() {
        if (_History24 != null) {
            return _History24!!
        }
        _History24 = ImageVector.Builder(
            name = "History24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(7f, 7f, 0f, true, true, -6.95f, 6.12f)
                arcToRelative(1f, 1f, 0f, true, false, -1.98f, -0.24f)
                arcTo(9f, 9f, 0f, true, false, 7f, 4.52f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.6f)
                curveToRelative(1.05f, -0.64f, 2.28f, -1f, 3.6f, -1f)
                close()
                moveToRelative(1f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(13f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _History24!!
    }

@Suppress("ObjectPropertyName")
private var _History24: ImageVector? = null
