package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkSquare12: ImageVector
    get() {
        if (_LinkSquare12 != null) {
            return _LinkSquare12!!
        }
        _LinkSquare12 = ImageVector.Builder(
            name = "LinkSquare12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.25f)
                curveTo(1f, 2f, 2f, 1f, 3.25f, 1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.22f, 0f, 2.2f, 0.96f, 2.25f, 2.16f)
                verticalLineToRelative(2.68f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.5f, 2.03f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.33f, 0.2f, 0.6f, 0.5f, 0.71f)
                verticalLineToRelative(1.53f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2f, -2.24f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(3f, 5.5f)
                curveTo(4f, 9.99f, 5f, 11f, 6.25f, 11f)
                horizontalLineToRelative(2.5f)
                curveTo(9.99f, 11f, 11f, 10f, 11f, 8.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -1.16f, -0.88f, -2.11f, -2f, -2.24f)
                verticalLineToRelative(1.53f)
                curveToRelative(0.3f, 0.1f, 0.5f, 0.38f, 0.5f, 0.71f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.13f)
                curveTo(4.63f, 4.43f, 4f, 5.27f, 4f, 6.25f)
                verticalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _LinkSquare12!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare12: ImageVector? = null
