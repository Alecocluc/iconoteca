package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReceiptPlay20: ImageVector
    get() {
        if (_ReceiptPlay20 != null) {
            return _ReceiptPlay20!!
        }
        _ReceiptPlay20 = ImageVector.Builder(
            name = "ReceiptPlay20",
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
                horizontalLineToRelative(-4.6f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -1.74f, -7f)
                horizontalLineToRelative(2.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.42f, 0.23f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 9.21f)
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
                moveToRelative(2.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(4f, 16f)
                curveToRelative(0f, 0.38f, 0.42f, 0.62f, 0.76f, 0.42f)
                lineToRelative(2.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.85f)
                lineToRelative(-2.5f, -1.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 13f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _ReceiptPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptPlay20: ImageVector? = null
