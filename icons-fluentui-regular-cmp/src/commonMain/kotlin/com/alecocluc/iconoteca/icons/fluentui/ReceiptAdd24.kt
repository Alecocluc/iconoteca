package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReceiptAdd24: ImageVector
    get() {
        if (_ReceiptAdd24 != null) {
            return _ReceiptAdd24!!
        }
        _ReceiptAdd24 = ImageVector.Builder(
            name = "ReceiptAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.25f)
                curveTo(4f, 4.01f, 5f, 3f, 6.25f, 3f)
                horizontalLineToRelative(9.5f)
                curveTo(16.99f, 3f, 18f, 4f, 18f, 5.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.77f)
                curveToRelative(0.3f, -0.46f, 0.53f, -0.97f, 0.7f, -1.5f)
                horizontalLineToRelative(3.82f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.83f)
                curveToRelative(-0.52f, 0.08f, -1.03f, 0.22f, -1.5f, 0.42f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(9.75f, 7.25f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -2.83f, -1.37f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.43f, -0.13f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(4.25f, 7f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(4f)
                close()
                moveTo(8.25f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(7f, 18f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ReceiptAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptAdd24: ImageVector? = null
