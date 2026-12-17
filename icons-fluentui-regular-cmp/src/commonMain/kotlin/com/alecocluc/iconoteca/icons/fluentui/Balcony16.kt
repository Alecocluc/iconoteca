package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Balcony16: ImageVector
    get() {
        if (_Balcony16 != null) {
            return _Balcony16!!
        }
        _Balcony16 = ImageVector.Builder(
            name = "Balcony16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.76f, 1.01f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 3.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 1f)
                horizontalLineToRelative(3f)
                lineToRelative(0.26f, 0.01f)
                close()
                moveTo(3.09f, 12f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(7f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                horizontalLineTo(3.1f)
                close()
                moveTo(3f, 11f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineTo(13f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -9f)
                curveTo(5.67f, 2f, 5f, 2.67f, 5f, 3.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.65f, 2f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _Balcony16!!
    }

@Suppress("ObjectPropertyName")
private var _Balcony16: ImageVector? = null
