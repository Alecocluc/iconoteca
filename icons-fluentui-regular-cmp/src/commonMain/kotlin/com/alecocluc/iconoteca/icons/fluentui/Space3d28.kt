package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d28: ImageVector
    get() {
        if (_Space3d28 != null) {
            return _Space3d28!!
        }
        _Space3d28 = ImageVector.Builder(
            name = "Space3d28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(6.75f, 4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(19f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                close()
                moveTo(4.5f, 17.17f)
                lineToRelative(2.14f, -2.67f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(2.67f)
                close()
                moveToRelative(1.26f, 0.83f)
                horizontalLineToRelative(4.53f)
                lineToRelative(1.1f, -3.5f)
                horizontalLineTo(8.56f)
                lineTo(5.76f, 18f)
                close()
                moveTo(4.5f, 19.5f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(1.82f)
                lineToRelative(1.26f, -4f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(6.9f, 0f)
                lineToRelative(-1.25f, 4f)
                horizontalLineToRelative(8.2f)
                lineToRelative(-1.25f, -4f)
                horizontalLineToRelative(-5.7f)
                close()
                moveToRelative(7.28f, 0f)
                lineToRelative(1.25f, 4f)
                horizontalLineToRelative(1.32f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(-4.82f)
                close()
                moveToRelative(3.56f, -1.5f)
                lineToRelative(-2.8f, -3.5f)
                horizontalLineTo(17.1f)
                lineToRelative(1.1f, 3.5f)
                horizontalLineToRelative(4.03f)
                close()
                moveToRelative(-5.6f, 0f)
                lineToRelative(-1.1f, -3.5f)
                horizontalLineToRelative(-2.58f)
                lineToRelative(-1.1f, 3.5f)
                horizontalLineToRelative(4.77f)
                close()
                moveToRelative(6.86f, -0.83f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(-2.14f)
                lineToRelative(2.14f, 2.67f)
                close()
            }
        }.build()
        return _Space3d28!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d28: ImageVector? = null
