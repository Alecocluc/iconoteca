package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video32: ImageVector
    get() {
        if (_Video32 != null) {
            return _Video32!!
        }
        _Video32 = ImageVector.Builder(
            name = "Video32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-10f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(28f, -0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineToRelative(-3.97f, 2.74f)
                verticalLineToRelative(10.72f)
                lineToRelative(3.97f, 2.74f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 22.25f)
                verticalLineTo(9.75f)
                close()
            }
        }.build()
        return _Video32!!
    }

@Suppress("ObjectPropertyName")
private var _Video32: ImageVector? = null
