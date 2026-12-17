package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rename20: ImageVector
    get() {
        if (_Rename20 != null) {
            return _Rename20!!
        }
        _Rename20 = ImageVector.Builder(
            name = "Rename20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-4f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                close()
                moveToRelative(11f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
            }
        }.build()
        return _Rename20!!
    }

@Suppress("ObjectPropertyName")
private var _Rename20: ImageVector? = null
