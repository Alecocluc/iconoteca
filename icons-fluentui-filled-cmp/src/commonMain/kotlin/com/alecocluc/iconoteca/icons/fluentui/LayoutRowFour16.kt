package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFour16: ImageVector
    get() {
        if (_LayoutRowFour16 != null) {
            return _LayoutRowFour16!!
        }
        _LayoutRowFour16 = ImageVector.Builder(
            name = "LayoutRowFour16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(12f)
                verticalLineTo(8.5f)
                horizontalLineTo(2f)
                close()
                moveToRelative(12f, -1f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(12f)
                close()
                moveTo(4.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(11.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(9.45f, -10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, -2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                horizontalLineToRelative(11.9f)
                close()
            }
        }.build()
        return _LayoutRowFour16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFour16: ImageVector? = null
