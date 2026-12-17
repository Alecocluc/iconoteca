package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAltText20: ImageVector
    get() {
        if (_ImageAltText20 != null) {
            return _ImageAltText20!!
        }
        _ImageAltText20 = ImageVector.Builder(
            name = "ImageAltText20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, 3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(9f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(3f, 10f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.56f, 1.74f)
                lineToRelative(-5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-5.4f, 5.3f)
                curveTo(3.22f, 15.25f, 3f, 14.64f, 3f, 14f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9.5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-8.23f, 7.45f)
                curveToRelative(0.49f, 0.35f, 1.08f, 0.55f, 1.73f, 0.55f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.24f, -0.2f, 1.73f, -0.55f)
                lineToRelative(-5.38f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-5.38f, 5.3f)
                close()
            }
        }.build()
        return _ImageAltText20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAltText20: ImageVector? = null
