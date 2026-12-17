package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Certificate20: ImageVector
    get() {
        if (_Certificate20 != null) {
            return _Certificate20!!
        }
        _Certificate20 = ImageVector.Builder(
            name = "Certificate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.67f)
                curveToRelative(0.29f, -0.35f, 0.62f, -0.66f, 1f, -0.91f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.24f)
                lineToRelative(-0.24f, 0.33f)
                verticalLineTo(15f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
                moveToRelative(-2.5f, 0.24f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 5f, 0f)
                verticalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineToRelative(-1.4f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0f)
                lineTo(3.8f, 18.4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 18f)
                verticalLineToRelative(-2.76f)
                close()
                moveTo(10.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Certificate20!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate20: ImageVector? = null
