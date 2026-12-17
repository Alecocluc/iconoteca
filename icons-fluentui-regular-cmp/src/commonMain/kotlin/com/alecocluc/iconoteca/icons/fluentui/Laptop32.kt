package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Laptop32: ImageVector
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
                moveTo(7.25f, 6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(9.5f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(17.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(28f, 7.45f, 26.54f, 6f, 24.75f, 6f)
                horizontalLineTo(7.25f)
                close()
                moveTo(6f, 9.25f)
                curveTo(6f, 8.56f, 6.56f, 8f, 7.25f, 8f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 20f, 6f, 19.44f, 6f, 18.75f)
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
