package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ruff: ImageVector
    get() {
        if (_Ruff != null) {
            return _Ruff!!
        }
        _Ruff = ImageVector.Builder(
            name = "Ruff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 0f)
                curveTo(1.338f, 0f, 0f, 1.338f, 0f, 3f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.662f, 1.338f, 3f, 3f, 3f)
                horizontalLineToRelative(18f)
                curveToRelative(1.662f, 0f, 3f, -1.338f, 3f, -3f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.662f, -1.338f, -3f, -3f, -3f)
                close()
                moveToRelative(4.2f, 7.2f)
                horizontalLineToRelative(8.641f)
                curveToRelative(0.53f, 0f, 0.959f, 0.43f, 0.959f, 0.959f)
                verticalLineToRelative(3.266f)
                curveToRelative(0f, 0.53f, -0.43f, 0.959f, -0.959f, 0.959f)
                horizontalLineToRelative(-0.961f)
                verticalLineToRelative(0.768f)
                horizontalLineToRelative(1.92f)
                verticalLineTo(16.8f)
                horizontalLineToRelative(-4.416f)
                verticalLineToRelative(-2.88f)
                horizontalLineToRelative(-0.768f)
                verticalLineToRelative(2.88f)
                horizontalLineTo(7.2f)
                close()
                moveToRelative(3.648f, 3.648f)
                verticalLineToRelative(0.768f)
                horizontalLineToRelative(2.304f)
                verticalLineToRelative(-0.768f)
                close()
            }
        }.build()
        return _Ruff!!
    }

@Suppress("ObjectPropertyName")
private var _Ruff: ImageVector? = null
