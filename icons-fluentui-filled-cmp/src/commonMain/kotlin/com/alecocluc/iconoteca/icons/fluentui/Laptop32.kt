package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Laptop32: ImageVector
    get() {
        if (_Laptop32 != null) {
            return _Laptop32!!
        }
        _Laptop32 = ImageVector.Builder(
            name = "Laptop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9.25f)
                curveTo(4f, 7.45f, 5.46f, 6f, 7.25f, 6f)
                horizontalLineToRelative(17.5f)
                curveTo(26.55f, 6f, 28f, 7.46f, 28f, 9.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(3f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(26f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _Laptop32!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop32: ImageVector? = null
