package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageAdd32: ImageVector
    get() {
        if (_ImageAdd32 != null) {
            return _ImageAdd32!!
        }
        _ImageAdd32 = ImageVector.Builder(
            name = "ImageAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 16f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(3f, 15.62f)
                arcToRelative(9f, 9f, 0f, false, false, 2f, 1.17f)
                verticalLineToRelative(7.71f)
                curveToRelative(0f, 0.29f, 0.05f, 0.57f, 0.14f, 0.83f)
                lineToRelative(9.1f, -9.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.53f, 0f)
                lineToRelative(9.1f, 9.1f)
                curveToRelative(0.08f, -0.26f, 0.13f, -0.54f, 0.13f, -0.83f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-7.7f)
                arcToRelative(9f, 9f, 0f, false, false, -1.18f, -2f)
                horizontalLineToRelative(8.88f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-8.88f)
                close()
                moveTo(25.5f, 26.8f)
                lineToRelative(-9.15f, -9.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(6.5f, 26.79f)
                curveToRelative(0.3f, 0.14f, 0.64f, 0.21f, 1f, 0.21f)
                horizontalLineToRelative(17f)
                curveToRelative(0.36f, 0f, 0.7f, -0.07f, 1f, -0.2f)
                close()
                moveTo(18f, 11f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _ImageAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAdd32: ImageVector? = null
