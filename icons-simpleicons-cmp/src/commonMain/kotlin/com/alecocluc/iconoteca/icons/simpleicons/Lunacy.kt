package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lunacy: ImageVector
    get() {
        if (_Lunacy != null) {
            return _Lunacy!!
        }
        _Lunacy = ImageVector.Builder(
            name = "Lunacy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.031f, 6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(11.996f)
                verticalLineToRelative(-6f)
                lineToRelative(-5.996f, 5.996f)
                close()
                moveToRelative(6.563f, 2.309f)
                arcToRelative(4.013f, 4.013f, 0f, false, true, -2.371f, -2.375f)
                arcToRelative(4.03f, 4.03f, 0f, false, true, -2.375f, 2.375f)
                arcToRelative(4.04f, 4.04f, 0f, false, true, 2.375f, 2.375f)
                arcToRelative(4.013f, 4.013f, 0f, false, true, 2.37f, -2.375f)
                close()
                moveTo(0f, 9.602f)
                curveToRelative(0f, -3.364f, 0f, -5.043f, 0.652f, -6.325f)
                arcTo(6.044f, 6.044f, 0f, false, true, 3.277f, 0.652f)
                curveTo(4.56f, 0f, 6.238f, 0f, 9.602f, 0f)
                horizontalLineToRelative(4.796f)
                curveToRelative(3.364f, 0f, 5.043f, 0f, 6.325f, 0.652f)
                arcToRelative(6.044f, 6.044f, 0f, false, true, 2.625f, 2.625f)
                curveTo(24f, 4.56f, 24f, 6.238f, 24f, 9.602f)
                verticalLineToRelative(4.796f)
                curveToRelative(0f, 3.364f, 0f, 5.043f, -0.652f, 6.325f)
                arcToRelative(6.044f, 6.044f, 0f, false, true, -2.625f, 2.625f)
                curveTo(19.44f, 24f, 17.762f, 24f, 14.398f, 24f)
                horizontalLineTo(9.602f)
                curveToRelative(-3.364f, 0f, -5.043f, 0f, -6.325f, -0.652f)
                arcToRelative(6.044f, 6.044f, 0f, false, true, -2.625f, -2.625f)
                curveTo(0f, 19.44f, 0f, 17.762f, 0f, 14.398f)
                close()
            }
        }.build()
        return _Lunacy!!
    }

@Suppress("ObjectPropertyName")
private var _Lunacy: ImageVector? = null
