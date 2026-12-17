package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Library32: ImageVector
    get() {
        if (_Library32 != null) {
            return _Library32!!
        }
        _Library32 = ImageVector.Builder(
            name = "Library32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 5.5f)
                verticalLineToRelative(21f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 29f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 26.5f)
                verticalLineToRelative(-21f)
                close()
                moveToRelative(9f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14.5f, 3f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 19f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-21f)
                close()
                moveToRelative(9.8f, 2.1f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -1.72f, 3.08f)
                lineToRelative(4.27f, 16.46f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, 2.98f, 1.77f)
                lineToRelative(1.87f, -0.52f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, 1.72f, -3.07f)
                lineTo(26.65f, 8.86f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -2.98f, -1.77f)
                lineToRelative(-1.87f, 0.52f)
                close()
            }
        }.build()
        return _Library32!!
    }

@Suppress("ObjectPropertyName")
private var _Library32: ImageVector? = null
