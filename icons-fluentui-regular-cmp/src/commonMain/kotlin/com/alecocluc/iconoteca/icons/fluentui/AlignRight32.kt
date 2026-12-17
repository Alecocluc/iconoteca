package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignRight32: ImageVector
    get() {
        if (_AlignRight32 != null) {
            return _AlignRight32!!
        }
        _AlignRight32 = ImageVector.Builder(
            name = "AlignRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                close()
                moveToRelative(-7.5f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, true, 25f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(15f)
                close()
                moveTo(23f, 8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-15f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(21.5f, 17f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 23.5f)
                verticalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(1.5f, 3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _AlignRight32!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight32: ImageVector? = null
