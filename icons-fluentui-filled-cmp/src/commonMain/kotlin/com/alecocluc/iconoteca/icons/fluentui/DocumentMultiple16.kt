package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentMultiple16: ImageVector
    get() {
        if (_DocumentMultiple16 != null) {
            return _DocumentMultiple16!!
        }
        _DocumentMultiple16 = ImageVector.Builder(
            name = "DocumentMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.21f)
                curveToRelative(2.1f, 0f, 3.79f, -1.7f, 3.79f, -3.79f)
                verticalLineTo(6f)
                close()
                moveTo(7f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(7f, 5.33f, 7.67f, 6f, 8.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-9f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(8f, 1.25f)
                close()
            }
        }.build()
        return _DocumentMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultiple16: ImageVector? = null
