package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReceiptSearch20: ImageVector
    get() {
        if (_ReceiptSearch20 != null) {
            return _ReceiptSearch20!!
        }
        _ReceiptSearch20 = ImageVector.Builder(
            name = "ReceiptSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4.26f)
                curveToRelative(0.32f, -0.12f, 0.65f, -0.2f, 1f, -0.23f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-3.88f)
                lineToRelative(1f, 1f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.33f, 7f)
                horizontalLineToRelative(3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                curveToRelative(0.47f, 0.17f, 0.9f, 0.41f, 1.28f, 0.72f)
                close()
                moveTo(15f, 16f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveTo(7.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-2f, 11f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(8.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 5.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ReceiptSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptSearch20: ImageVector? = null
