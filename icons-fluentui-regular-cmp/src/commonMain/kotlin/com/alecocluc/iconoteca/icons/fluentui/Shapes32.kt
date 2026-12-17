package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shapes32: ImageVector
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
                moveTo(5f, 12f)
                arcToRelative(7f, 7f, 0f, false, true, 13.84f, -1.5f)
                horizontalLineToRelative(2.04f)
                arcTo(9f, 9f, 0f, true, false, 10.5f, 20.88f)
                verticalLineToRelative(-2.04f)
                arcTo(7f, 7f, 0f, false, true, 5f, 12f)
                close()
                moveToRelative(11.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(14f, 16.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Shapes32!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes32: ImageVector? = null
