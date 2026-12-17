package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalStar16: ImageVector
    get() {
        if (_DataBarVerticalStar16 != null) {
            return _DataBarVerticalStar16!!
        }
        _DataBarVerticalStar16 = ImageVector.Builder(
            name = "DataBarVerticalStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(4.1f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 3f, -0.58f)
                verticalLineTo(2.5f)
                close()
                moveToRelative(-4f, 3f)
                verticalLineToRelative(1.76f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -1.8f, 5.71f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                close()
                moveTo(2.5f, 7f)
                curveTo(3.33f, 7f, 4f, 7.67f, 4f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-3f)
                curveTo(1f, 7.67f, 1.67f, 7f, 2.5f, 7f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.02f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.47f, 1.53f)
                horizontalLineTo(9f)
                curveToRelative(-0.48f, 0f, -0.68f, 0.65f, -0.3f, 0.95f)
                lineToRelative(1.26f, 0.94f)
                lineToRelative(-0.48f, 1.53f)
                curveToRelative(-0.15f, 0.49f, 0.38f, 0.89f, 0.77f, 0.59f)
                lineToRelative(1.25f, -0.95f)
                lineToRelative(1.25f, 0.95f)
                curveToRelative(0.4f, 0.3f, 0.92f, -0.1f, 0.77f, -0.59f)
                lineToRelative(-0.48f, -1.53f)
                lineToRelative(1.25f, -0.94f)
                curveToRelative(0.4f, -0.3f, 0.2f, -0.95f, -0.3f, -0.95f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.47f, -1.53f)
                close()
            }
        }.build()
        return _DataBarVerticalStar16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalStar16: ImageVector? = null
