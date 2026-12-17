package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vip16: ImageVector
    get() {
        if (_Vip16 != null) {
            return _Vip16!!
        }
        _Vip16 = ImageVector.Builder(
            name = "Vip16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-9f, 1f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(2.8f, 2.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, 0.44f)
                lineToRelative(-1.75f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0f)
                lineTo(2.8f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.44f)
                lineTo(5f, 8.63f)
                lineToRelative(1.3f, -2.6f)
                close()
                moveToRelative(2.2f, -0.28f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(3.13f, 0f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 0f, 3.25f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.13f)
                close()
                moveTo(11f, 8f)
                horizontalLineToRelative(0.63f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                horizontalLineTo(11f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Vip16!!
    }

@Suppress("ObjectPropertyName")
private var _Vip16: ImageVector? = null
