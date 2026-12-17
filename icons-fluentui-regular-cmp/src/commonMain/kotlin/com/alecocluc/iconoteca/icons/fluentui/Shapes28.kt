package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shapes28: ImageVector
    get() {
        if (_Shapes28 != null) {
            return _Shapes28!!
        }
        _Shapes28 = ImageVector.Builder(
            name = "Shapes28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 16.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 6.5f, -6.5f)
                horizontalLineTo(18f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 8f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(4.75f, -5.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 14.75f)
                verticalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.75f, 26f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 22.25f)
                verticalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 11f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-2.25f, 3.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Shapes28!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes28: ImageVector? = null
