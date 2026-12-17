package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReceiptCube20: ImageVector
    get() {
        if (_ReceiptCube20 != null) {
            return _ReceiptCube20!!
        }
        _ReceiptCube20 = ImageVector.Builder(
            name = "ReceiptCube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9.94f)
                arcToRelative(2f, 2f, 0f, false, false, 0.06f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.1f, -1.79f)
                lineTo(7.46f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.03f, 0f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.82f)
                lineToRelative(-1.23f, -0.6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.78f, 0f)
                lineTo(4f, 9.25f)
                verticalLineTo(5f)
                close()
                moveToRelative(11f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                close()
                moveTo(7.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0.95f, 5.6f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.9f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, 0.9f)
                lineToRelative(3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 0f)
                lineToRelative(3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.9f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.9f)
                close()
                moveToRelative(-6.41f, 1.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.26f)
                lineToRelative(2.3f, 0.99f)
                lineToRelative(2.3f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.93f)
                lineToRelative(-2.2f, 0.94f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-2.67f)
                lineToRelative(-2.2f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, -0.66f)
                close()
            }
        }.build()
        return _ReceiptCube20!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptCube20: ImageVector? = null
