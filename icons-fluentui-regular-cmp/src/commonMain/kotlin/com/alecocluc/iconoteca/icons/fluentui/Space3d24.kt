package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d24: ImageVector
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
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(15f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 14.08f)
                lineToRelative(1.19f, -1.58f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(1.58f)
                close()
                moveToRelative(1.19f, 0.92f)
                horizontalLineToRelative(3.29f)
                lineToRelative(0.62f, -2.5f)
                horizontalLineTo(7.56f)
                lineTo(5.7f, 15f)
                close()
                moveTo(4.5f, 16.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.6f)
                lineToRelative(0.75f, -3f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(5.65f, 0f)
                lineToRelative(-0.75f, 3f)
                horizontalLineToRelative(5.66f)
                lineToRelative(-0.94f, -3f)
                horizontalLineToRelative(-3.97f)
                close()
                moveToRelative(5.54f, 0f)
                lineToRelative(0.94f, 3f)
                horizontalLineToRelative(1.12f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-3.8f)
                close()
                moveToRelative(2.62f, -1.5f)
                lineToRelative(-1.87f, -2.5f)
                horizontalLineToRelative(-2f)
                lineToRelative(0.78f, 2.5f)
                horizontalLineToRelative(3.1f)
                close()
                moveToRelative(-4.66f, 0f)
                lineToRelative(-0.78f, -2.5f)
                horizontalLineToRelative(-1.72f)
                lineToRelative(-0.63f, 2.5f)
                horizontalLineToRelative(3.13f)
                close()
                moveToRelative(5.85f, -0.92f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(1.19f, 1.58f)
                close()
            }
        }.build()
        return _Space3d24!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d24: ImageVector? = null
