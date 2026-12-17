package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageOff20: ImageVector
    get() {
        if (_ImageOff20 != null) {
            return _ImageOff20!!
        }
        _ImageOff20 = ImageVector.Builder(
            name = "ImageOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.4f, 1.41f)
                arcTo(2.99f, 2.99f, 0f, false, false, 3f, 6f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.55f, 1.74f)
                lineToRelative(5.39f, -5.39f)
                curveToRelative(0.12f, -0.12f, 0.26f, -0.22f, 0.41f, -0.29f)
                lineToRelative(0.98f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, 0.02f)
                lineToRelative(-5.39f, 5.39f)
                curveToRelative(0.5f, 0.34f, 1.1f, 0.55f, 1.74f, 0.55f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.55f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(17f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -0.1f, 0.78f)
                lineTo(5.22f, 3.1f)
                arcTo(3f, 3f, 0f, false, true, 6f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-2.5f, -7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
            }
        }.build()
        return _ImageOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff20: ImageVector? = null
