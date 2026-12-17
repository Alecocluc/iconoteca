package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentTable16: ImageVector
    get() {
        if (_DocumentTable16 != null) {
            return _DocumentTable16!!
        }
        _DocumentTable16 = ImageVector.Builder(
            name = "DocumentTable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 9.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                curveTo(11f, 8.56f, 10.44f, 8f, 9.75f, 8f)
                horizontalLineToRelative(-3.5f)
                curveTo(5.56f, 8f, 5f, 8.56f, 5f, 9.25f)
                close()
                moveToRelative(1f, 0f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(4f, 0.75f)
                horizontalLineTo(8f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(10f)
                close()
                moveToRelative(-2f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                close()
                moveTo(3f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.5f, 3f)
                horizontalLineToRelative(2.3f)
                lineTo(9f, 2.2f)
                verticalLineToRelative(2.3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _DocumentTable16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTable16: ImageVector? = null
