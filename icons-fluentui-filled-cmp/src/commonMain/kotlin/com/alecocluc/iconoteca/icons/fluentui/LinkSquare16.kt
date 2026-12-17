package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkSquare16: ImageVector
    get() {
        if (_LinkSquare16 != null) {
            return _LinkSquare16!!
        }
        _LinkSquare16 = ImageVector.Builder(
            name = "LinkSquare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.25f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveTo(8.99f, 2f, 10f, 3f, 10f, 4.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.98f, -0.63f, 1.81f, -1.5f, 2.12f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.75f)
                curveTo(3.01f, 10f, 2f, 9f, 2f, 7.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(4f, 7.5f)
                curveTo(6f, 12.99f, 7f, 14f, 8.25f, 14f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3.5f)
                curveTo(14f, 7.01f, 13f, 6f, 11.75f, 6f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.13f)
                curveTo(6.63f, 6.43f, 6f, 7.27f, 6f, 8.25f)
                verticalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _LinkSquare16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare16: ImageVector? = null
