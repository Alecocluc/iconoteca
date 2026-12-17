package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple20: ImageVector
    get() {
        if (_ImageMultiple20 != null) {
            return _ImageMultiple20!!
        }
        _ImageMultiple20 = ImageVector.Builder(
            name = "ImageMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.55f, 1.74f)
                lineTo(7.6f, 9.7f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(4.04f, 4.03f)
                curveToRelative(0.34f, -0.5f, 0.55f, -1.1f, 0.55f, -1.74f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(1.24f, 7.95f)
                lineTo(9.7f, 10.4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-4.03f, 4.04f)
                curveToRelative(0.5f, 0.34f, 1.1f, 0.55f, 1.74f, 0.55f)
                horizontalLineToRelative(6f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.55f)
                close()
                moveTo(5.76f, 16f)
                arcTo(3f, 3f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.24f)
                verticalLineToRelative(6.74f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.36f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 16f)
                horizontalLineTo(5.76f)
                close()
            }
        }.build()
        return _ImageMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple20: ImageVector? = null
