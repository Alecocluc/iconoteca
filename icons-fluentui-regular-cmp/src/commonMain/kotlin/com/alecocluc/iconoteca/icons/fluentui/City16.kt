package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.City16: ImageVector
    get() {
        if (_City16 != null) {
            return _City16!!
        }
        _City16 = ImageVector.Builder(
            name = "City16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(7.8f)
                curveToRelative(0f, -0.51f, 0.26f, -0.99f, 0.68f, -1.27f)
                lineToRelative(2f, -1.3f)
                curveToRelative(0.1f, -0.06f, 0.21f, -0.11f, 0.32f, -0.15f)
                verticalLineTo(3.5f)
                curveTo(5f, 2.67f, 5.67f, 2f, 6.5f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6f, 5.08f)
                curveToRelative(0.56f, 0.2f, 1f, 0.73f, 1f, 1.42f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.65f, 0.42f, -1.2f, 1f, -1.41f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.58f)
                close()
                moveTo(10.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-5.27f, -0.92f)
                lineToRelative(-2f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, 0.41f)
                verticalLineToRelative(4.71f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.42f)
                close()
            }
        }.build()
        return _City16!!
    }

@Suppress("ObjectPropertyName")
private var _City16: ImageVector? = null
