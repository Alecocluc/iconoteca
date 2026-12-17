package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeRb16: ImageVector
    get() {
        if (_CodeRb16 != null) {
            return _CodeRb16!!
        }
        _CodeRb16 = ImageVector.Builder(
            name = "CodeRb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.28f, 7.9f)
                arcTo(2.24f, 2.24f, 0f, false, false, 11.75f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.28f, -4.1f)
                close()
                moveTo(13f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.25f)
                horizontalLineTo(10f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.75f)
                arcTo(1.25f, 1.25f, 0f, false, true, 13f, 6.25f)
                close()
                moveTo(12f, 11f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(-4f, 0.06f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.18f, -0.55f)
                arcToRelative(5.83f, 5.83f, 0f, false, false, -1.1f, -2.24f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5.75f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                curveToRelative(1.07f, 0f, 1.49f, 1.09f, 1.85f, 2.3f)
                curveToRelative(0.2f, 0.67f, 0.37f, 1.2f, 0.9f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.94f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _CodeRb16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeRb16: ImageVector? = null
