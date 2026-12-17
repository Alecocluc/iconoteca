package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d24: ImageVector
    get() {
        if (_Space3d24 != null) {
            return _Space3d24!!
        }
        _Space3d24 = ImageVector.Builder(
            name = "Space3d24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.81f)
                lineToRelative(-2.25f, -3f)
                horizontalLineToRelative(1.56f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.56f)
                lineToRelative(-2.25f, 3f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                close()
                moveTo(15.7f, 16.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-0.67f)
                lineToRelative(-0.36f, -1.22f)
                lineToRelative(-1.03f, -3.28f)
                close()
                moveTo(18.3f, 15f)
                horizontalLineToRelative(-3.09f)
                lineToRelative(-0.93f, -3f)
                horizontalLineToRelative(1.77f)
                lineToRelative(2.25f, 3f)
                close()
                moveToRelative(-7.79f, 0f)
                horizontalLineToRelative(3.13f)
                lineToRelative(-0.94f, -3f)
                horizontalLineToRelative(-1.44f)
                lineToRelative(-0.75f, 3f)
                close()
                moveToRelative(3.6f, 1.5f)
                horizontalLineToRelative(-3.97f)
                lineTo(9.02f, 21f)
                horizontalLineToRelative(6.5f)
                lineToRelative(-0.24f, -0.78f)
                lineToRelative(-1.16f, -3.72f)
                close()
                moveTo(9.72f, 12f)
                lineToRelative(-0.74f, 3f)
                horizontalLineToRelative(-3.3f)
                lineToRelative(2.26f, -3f)
                horizontalLineToRelative(1.79f)
                close()
                moveTo(8.6f, 16.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(1.23f)
                lineToRelative(1.12f, -4.5f)
                close()
            }
        }.build()
        return _Space3d24!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d24: ImageVector? = null
