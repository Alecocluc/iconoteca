package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignBottom32: ImageVector
    get() {
        if (_AlignBottom32 != null) {
            return _AlignBottom32!!
        }
        _AlignBottom32 = ImageVector.Builder(
            name = "AlignBottom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 29f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1f, -7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 25f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 6.5f)
                verticalLineToRelative(15f)
                close()
                moveTo(8.5f, 23f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 21.5f)
                verticalLineToRelative(-15f)
                curveTo(7f, 5.67f, 7.67f, 5f, 8.5f, 5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(8.5f, -1.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 9f)
                horizontalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(3.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _AlignBottom32!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom32: ImageVector? = null
