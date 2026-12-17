package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCopy24: ImageVector
    get() {
        if (_DocumentCopy24 != null) {
            return _DocumentCopy24!!
        }
        _DocumentCopy24 = ImageVector.Builder(
            name = "DocumentCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.75f)
                verticalLineTo(2f)
                horizontalLineTo(8.75f)
                curveTo(7.51f, 2f, 6.5f, 3f, 6.5f, 4.25f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(-4.75f)
                curveTo(14.01f, 9f, 13f, 8f, 13f, 6.75f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(2.5f)
                lineToRelative(5f, 5f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(-9f, -2.12f)
                curveTo(4.63f, 4.93f, 4f, 5.77f, 4f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 22f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.8f, -0.62f, 2.12f, -1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineTo(4.63f)
                close()
            }
        }.build()
        return _DocumentCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy24: ImageVector? = null
