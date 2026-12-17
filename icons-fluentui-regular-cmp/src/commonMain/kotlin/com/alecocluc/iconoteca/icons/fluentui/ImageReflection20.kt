package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageReflection20: ImageVector
    get() {
        if (_ImageReflection20 != null) {
            return _ImageReflection20!!
        }
        _ImageReflection20 = ImageVector.Builder(
            name = "ImageReflection20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 1.34f, 2.5f)
                arcTo(3f, 3f, 0f, false, false, 4f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, -1.02f, -0.28f)
                lineToRelative(3.53f, -3.52f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.98f, 0f)
                lineToRelative(3.53f, 3.52f)
                arcTo(2f, 2f, 0f, false, true, 13f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -1.34f, -2.5f)
                arcTo(3f, 3f, 0f, false, false, 16f, 12f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(1.8f, 6.5f)
                lineToRelative(-3.52f, 3.52f)
                arcTo(2f, 2f, 0f, false, true, 5f, 12f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -0.28f, 1.02f)
                lineTo(11.2f, 9.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                close()
                moveToRelative(0.7f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(13f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _ImageReflection20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageReflection20: ImageVector? = null
