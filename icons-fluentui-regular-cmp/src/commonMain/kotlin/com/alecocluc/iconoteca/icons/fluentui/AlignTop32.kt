package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignTop32: ImageVector
    get() {
        if (_AlignTop32 != null) {
            return _AlignTop32!!
        }
        _AlignTop32 = ImageVector.Builder(
            name = "AlignTop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 7f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 25.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(8.5f, 9f)
                curveTo(7.67f, 9f, 7f, 9.67f, 7f, 10.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-15f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(8.5f, 1.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 20.5f, 7f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, -3.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(20.5f, 9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _AlignTop32!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop32: ImageVector? = null
