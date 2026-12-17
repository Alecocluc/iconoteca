package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board32: ImageVector
    get() {
        if (_Board32 != null) {
            return _Board32!!
        }
        _Board32 = ImageVector.Builder(
            name = "Board32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(17f)
                close()
                moveToRelative(14f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(20f)
                horizontalLineTo(17f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(15f, 10f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(15f)
                verticalLineToRelative(7f)
                close()
            }
        }.build()
        return _Board32!!
    }

@Suppress("ObjectPropertyName")
private var _Board32: ImageVector? = null
