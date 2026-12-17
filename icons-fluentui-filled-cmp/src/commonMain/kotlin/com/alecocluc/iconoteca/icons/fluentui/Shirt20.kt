package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shirt20: ImageVector
    get() {
        if (_Shirt20 != null) {
            return _Shirt20!!
        }
        _Shirt20 = ImageVector.Builder(
            name = "Shirt20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.42f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.57f, 0.38f)
                curveTo(8.13f, 3.95f, 8.74f, 5f, 10f, 5f)
                curveToRelative(1.26f, 0f, 1.87f, -1.05f, 2.01f, -1.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.34f)
                lineToRelative(4.62f, 1.85f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, 1.09f)
                lineToRelative(-0.37f, 2.18f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.84f)
                horizontalLineTo(15f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(9f)
                horizontalLineTo(3.42f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.84f)
                lineToRelative(-0.37f, -2.18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.62f, -1.1f)
                lineTo(7.3f, 3.05f)
                lineToRelative(0.1f, -0.03f)
                close()
            }
        }.build()
        return _Shirt20!!
    }

@Suppress("ObjectPropertyName")
private var _Shirt20: ImageVector? = null
