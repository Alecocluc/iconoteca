package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageReflection24: ImageVector
    get() {
        if (_ImageReflection24 != null) {
            return _ImageReflection24!!
        }
        _ImageReflection24 = ImageVector.Builder(
            name = "ImageReflection24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(0.67f, 9.24f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1f, -0.46f, -1.9f, -1.17f, -2.5f)
                curveToRelative(0.71f, -0.6f, 1.17f, -1.5f, 1.17f, -2.5f)
                verticalLineToRelative(-9f)
                curveTo(20f, 4.45f, 18.54f, 3f, 16.75f, 3f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 6.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1f, 0.46f, 1.9f, 1.17f, 2.5f)
                curveToRelative(-0.71f, 0.6f, -1.17f, 1.5f, -1.17f, 2.5f)
                verticalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(7.08f)
                lineToRelative(4.4f, -4.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0f)
                lineToRelative(4.4f, 4.3f)
                close()
                moveTo(7.25f, 4.5f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.34f, -0.1f, 0.66f, -0.27f, 0.93f)
                lineToRelative(-4.66f, -4.55f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.14f, 0f)
                lineToRelative(-4.66f, 4.55f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, -0.27f, -0.93f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(4f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _ImageReflection24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageReflection24: ImageVector? = null
