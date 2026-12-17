package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareMultiple32: ImageVector
    get() {
        if (_SquareMultiple32 != null) {
            return _SquareMultiple32!!
        }
        _SquareMultiple32 = ImageVector.Builder(
            name = "SquareMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.11f, 5.5f)
                horizontalLineToRelative(2.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.3f, -1.5f)
                horizontalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.51f, 2.3f)
                verticalLineToRelative(2.09f)
                arcTo(4.5f, 4.5f, 0f, false, false, 30f, 19.5f)
                verticalLineToRelative(-11f)
                arcTo(6.5f, 6.5f, 0f, false, false, 23.5f, 2f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.39f, 3.5f)
                close()
                moveTo(6.5f, 7f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 11.5f)
                verticalLineToRelative(14f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 30f)
                horizontalLineToRelative(14f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 7f)
                horizontalLineToRelative(-14f)
                close()
            }
        }.build()
        return _SquareMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple32: ImageVector? = null
