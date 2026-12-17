package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageReflection24: ImageVector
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
                moveTo(4f, 6.25f)
                curveTo(4f, 4.45f, 5.46f, 3f, 7.25f, 3f)
                horizontalLineToRelative(9.5f)
                curveTo(18.55f, 3f, 20f, 4.46f, 20f, 6.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1f, -0.46f, 1.9f, -1.17f, 2.5f)
                curveToRelative(0.71f, 0.6f, 1.17f, 1.5f, 1.17f, 2.5f)
                verticalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1f)
                horizontalLineToRelative(-1.6f)
                curveToRelative(0.04f, 0.08f, 0.05f, 0.16f, 0.05f, 0.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(21f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 21f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1f, 0.46f, -1.9f, 1.17f, -2.5f)
                arcTo(3.27f, 3.27f, 0f, false, true, 4f, 15.25f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(1.78f, 9.95f)
                curveToRelative(0.29f, 0.45f, 0.78f, 0.75f, 1.33f, 0.8f)
                lineToRelative(4.37f, -4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, 0f)
                lineTo(16.92f, 17f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.31f, -0.81f)
                lineToRelative(-4.66f, -4.54f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.14f, 0f)
                lineTo(5.78f, 16.2f)
                close()
                moveTo(15f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcTo(1.25f, 1.25f, 0f, false, false, 15f, 9f)
                close()
            }
        }.build()
        return _ImageReflection24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageReflection24: ImageVector? = null
