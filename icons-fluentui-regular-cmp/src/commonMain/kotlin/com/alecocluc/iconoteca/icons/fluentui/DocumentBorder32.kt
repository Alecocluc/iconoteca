package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentBorder32: ImageVector
    get() {
        if (_DocumentBorder32 != null) {
            return _DocumentBorder32!!
        }
        _DocumentBorder32 = ImageVector.Builder(
            name = "DocumentBorder32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                close()
                moveTo(7f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
                moveToRelative(3.25f, 0f)
                curveTo(9.56f, 6f, 9f, 6.56f, 9f, 7.25f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.25f)
                curveTo(23f, 6.56f, 22.44f, 6f, 21.75f, 6f)
                horizontalLineToRelative(-11.5f)
                close()
                moveTo(11f, 24f)
                verticalLineTo(8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _DocumentBorder32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBorder32: ImageVector? = null
