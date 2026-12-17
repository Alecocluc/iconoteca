package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Temperature32: ImageVector
    get() {
        if (_Temperature32 != null) {
            return _Temperature32!!
        }
        _Temperature32 = ImageVector.Builder(
            name = "Temperature32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(9.97f)
                lineToRelative(-0.33f, 0.3f)
                arcTo(4.99f, 4.99f, 0f, false, false, 16f, 27f)
                arcToRelative(5f, 5f, 0f, false, false, 3.33f, -8.73f)
                lineToRelative(-0.33f, -0.3f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(-5f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                verticalLineToRelative(9.1f)
                arcToRelative(7f, 7f, 0f, true, true, -10f, 0f)
                verticalLineTo(8f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.17f)
                arcToRelative(3f, 3f, 0f, true, true, -2f, 0f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Temperature32!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature32: ImageVector? = null
