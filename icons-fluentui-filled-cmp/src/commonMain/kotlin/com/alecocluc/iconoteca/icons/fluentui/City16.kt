package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.City16: ImageVector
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
                moveTo(8.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -1.2f, 0.86f, -2.21f, 2f, -2.45f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(4f, 12.5f)
                horizontalLineTo(10f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.82f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(4.84f, 5.13f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 5.76f)
                verticalLineToRelative(7.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(7.8f)
                curveToRelative(0f, -0.51f, 0.26f, -0.99f, 0.68f, -1.27f)
                lineToRelative(2.16f, -1.4f)
                close()
            }
        }.build()
        return _City16!!
    }

@Suppress("ObjectPropertyName")
private var _City16: ImageVector? = null
