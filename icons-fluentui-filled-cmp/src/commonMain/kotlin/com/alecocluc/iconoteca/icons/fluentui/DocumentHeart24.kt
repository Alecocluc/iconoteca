package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeart24: ImageVector
    get() {
        if (_DocumentHeart24 != null) {
            return _DocumentHeart24!!
        }
        _DocumentHeart24 = ImageVector.Builder(
            name = "DocumentHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9.49f)
                lineToRelative(3.17f, -3.17f)
                arcToRelative(4.47f, 4.47f, 0f, false, false, -5.65f, -6.87f)
                curveToRelative(-0.9f, -0.6f, -1.97f, -0.85f, -3.01f, -0.73f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(7.01f, 22.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-4.4f, -4.4f)
                arcToRelative(3.47f, 3.47f, 0f, true, true, 4.9f, -4.91f)
                lineToRelative(0.03f, 0.04f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(3.47f, 3.47f, 0f, true, true, 4.9f, 4.9f)
                lineToRelative(-4.4f, 4.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.22f)
                close()
            }
        }.build()
        return _DocumentHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeart24: ImageVector? = null
