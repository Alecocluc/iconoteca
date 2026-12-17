package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.History20: ImageVector
    get() {
        if (_History20 != null) {
            return _History20!!
        }
        _History20 = ImageVector.Builder(
            name = "History20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(6f, 6f, 0f, true, true, -5.98f, 5.54f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.08f)
                arcTo(7f, 7f, 0f, true, false, 5f, 5.1f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.53f)
                curveToRelative(1.1f, -1.23f, 2.7f, -2f, 4.47f, -2f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(6.5f)
                close()
            }
        }.build()
        return _History20!!
    }

@Suppress("ObjectPropertyName")
private var _History20: ImageVector? = null
