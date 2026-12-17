package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Library28: ImageVector
    get() {
        if (_Library28 != null) {
            return _Library28!!
        }
        _Library28 = ImageVector.Builder(
            name = "Library28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.99f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(9.08f, 3.54f)
                lineToRelative(3.86f, 15.49f)
                arcToRelative(2f, 2f, 0f, false, true, -1.46f, 2.42f)
                lineToRelative(-1.96f, 0.49f)
                arcToRelative(2f, 2f, 0f, false, true, -2.42f, -1.46f)
                lineTo(16.23f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, -2.42f)
                lineToRelative(1.97f, -0.5f)
                arcToRelative(2f, 2f, 0f, false, true, 2.42f, 1.46f)
                close()
            }
        }.build()
        return _Library28!!
    }

@Suppress("ObjectPropertyName")
private var _Library28: ImageVector? = null
