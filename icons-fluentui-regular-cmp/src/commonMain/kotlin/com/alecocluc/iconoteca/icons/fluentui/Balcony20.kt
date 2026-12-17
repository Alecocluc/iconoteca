package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Balcony20: ImageVector
    get() {
        if (_Balcony20 != null) {
            return _Balcony20!!
        }
        _Balcony20 = ImageVector.Builder(
            name = "Balcony20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                close()
                moveTo(4f, 14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(9f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineTo(13f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(3.6f, -4.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.98f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2.5f)
                lineToRelative(0.1f, 0.01f)
                close()
            }
        }.build()
        return _Balcony20!!
    }

@Suppress("ObjectPropertyName")
private var _Balcony20: ImageVector? = null
