package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Laptop28: ImageVector
    get() {
        if (_Laptop28 != null) {
            return _Laptop28!!
        }
        _Laptop28 = ImageVector.Builder(
            name = "Laptop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 5f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24f, 7.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21.25f, 19f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 16.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(-2f, 13.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Laptop28!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop28: ImageVector? = null
