package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ImageAltText32: ImageVector
    get() {
        if (_ImageAltText32 != null) {
            return _ImageAltText32!!
        }
        _ImageAltText32 = ImageVector.Builder(
            name = "ImageAltText32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 3.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 15f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 1f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(0.75f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(-0.75f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(4f, 25.5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.6f, 0.15f, 1.15f, 0.4f, 1.64f)
                lineToRelative(9.82f, -9.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.56f, 0f)
                lineToRelative(9.82f, 9.9f)
                curveToRelative(0.25f, -0.5f, 0.4f, -1.05f, 0.4f, -1.64f)
                verticalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-8f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 25.5f)
                close()
                moveTo(8.5f, 29f)
                horizontalLineToRelative(17f)
                curveToRelative(0.98f, 0f, 1.86f, -0.4f, 2.5f, -1.05f)
                lineToRelative(-9.93f, -10.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.14f, 0f)
                lineTo(6f, 27.95f)
                arcTo(3.49f, 3.49f, 0f, false, false, 8.5f, 29f)
                close()
                moveTo(26f, 12f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _ImageAltText32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAltText32: ImageVector? = null
