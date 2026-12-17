package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shapes32: ImageVector
    get() {
        if (_Shapes32 != null) {
            return _Shapes32!!
        }
        _Shapes32 = ImageVector.Builder(
            name = "Shapes32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, false, true, 17.88f, -1.5f)
                horizontalLineTo(16.5f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(4.38f)
                arcTo(9f, 9f, 0f, false, true, 3f, 12f)
                close()
                moveToRelative(9f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                horizontalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Shapes32!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes32: ImageVector? = null
