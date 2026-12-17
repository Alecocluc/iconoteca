package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageReflection20: ImageVector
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
                moveTo(4f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -1.34f, 2.5f)
                arcTo(3f, 3f, 0f, false, true, 16f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 1.34f, -2.5f)
                arcTo(3f, 3f, 0f, false, true, 4f, 12f)
                verticalLineTo(6f)
                close()
                moveToRelative(1.98f, 7.72f)
                lineToRelative(3.53f, -3.52f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.98f, 0f)
                lineToRelative(3.53f, 3.52f)
                curveToRelative(0.29f, -0.17f, 0.53f, -0.41f, 0.7f, -0.7f)
                lineTo(11.2f, 9.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineToRelative(-3.52f, 3.53f)
                curveToRelative(0.17f, 0.29f, 0.41f, 0.53f, 0.7f, 0.7f)
                close()
                moveTo(13f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _ImageReflection20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageReflection20: ImageVector? = null
