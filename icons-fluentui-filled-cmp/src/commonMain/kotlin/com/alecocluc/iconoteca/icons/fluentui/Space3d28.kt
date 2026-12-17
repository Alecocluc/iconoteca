package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d28: ImageVector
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
                verticalLineTo(18f)
                horizontalLineToRelative(-0.84f)
                lineToRelative(-3.2f, -4f)
                horizontalLineToRelative(2.54f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(2.54f)
                lineToRelative(-3.2f, 4f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                close()
                moveTo(18.68f, 19.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(1.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineToRelative(-0.87f)
                lineToRelative(-0.29f, -0.97f)
                lineToRelative(-1.41f, -4.53f)
                close()
                moveToRelative(3.56f, -1.5f)
                horizontalLineTo(18.2f)
                lineToRelative(-1.26f, -4f)
                horizontalLineToRelative(2.09f)
                lineToRelative(3.2f, 4f)
                close()
                moveToRelative(-10.37f, 0f)
                horizontalLineToRelative(4.76f)
                lineToRelative(-1.25f, -4f)
                horizontalLineToRelative(-2.26f)
                lineToRelative(-1.25f, 4f)
                close()
                moveToRelative(5.23f, 1.5f)
                horizontalLineToRelative(-5.7f)
                lineToRelative(-1.56f, 4.97f)
                lineToRelative(-0.16f, 0.53f)
                horizontalLineToRelative(9.13f)
                lineToRelative(-0.15f, -0.53f)
                lineToRelative(-1.56f, -4.97f)
                close()
                moveTo(11.55f, 14f)
                lineToRelative(-1.26f, 4f)
                horizontalLineTo(5.76f)
                lineToRelative(3.2f, -4f)
                horizontalLineToRelative(2.59f)
                close()
                moveToRelative(-1.72f, 5.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(8.1f)
                lineToRelative(0.31f, -0.98f)
                lineToRelative(1.42f, -4.52f)
                close()
            }
        }.build()
        return _Space3d28!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d28: ImageVector? = null
