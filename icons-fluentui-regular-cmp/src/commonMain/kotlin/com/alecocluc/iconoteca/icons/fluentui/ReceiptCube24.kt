package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReceiptCube24: ImageVector
    get() {
        if (_ReceiptCube24 != null) {
            return _ReceiptCube24!!
        }
        _ReceiptCube24 = ImageVector.Builder(
            name = "ReceiptCube24",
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
                horizontalLineToRelative(-7.08f)
                curveToRelative(0.21f, -0.37f, 0.33f, -0.8f, 0.33f, -1.25f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.62f, 0.21f)
                lineTo(4f, 11.7f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(9.75f, 7.25f)
                horizontalLineTo(9.59f)
                lineToRelative(-2.04f, -1.02f)
                curveToRelative(0.1f, -0.28f, 0.38f, -0.48f, 0.7f, -0.48f)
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
                moveToRelative(1.92f, 6.9f)
                lineToRelative(-3.5f, -1.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0f)
                lineToRelative(-3.5f, 1.75f)
                curveToRelative(-0.5f, 0.25f, -0.83f, 0.77f, -0.83f, 1.34f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.57f, 0.32f, 1.09f, 0.83f, 1.34f)
                lineToRelative(3.5f, 1.75f)
                curveToRelative(0.42f, 0.22f, 0.92f, 0.22f, 1.34f, 0f)
                lineToRelative(3.5f, -1.75f)
                curveToRelative(0.5f, -0.25f, 0.83f, -0.77f, 0.83f, -1.34f)
                verticalLineToRelative(-4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, -1.34f)
                close()
                moveToRelative(-7.62f, 1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, -0.23f)
                lineTo(6f, 16.45f)
                lineToRelative(2.78f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.44f, 0.9f)
                lineTo(6.5f, 17.3f)
                verticalLineToRelative(3.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3.2f)
                lineToRelative(-2.72f, -1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, -0.67f)
                close()
            }
        }.build()
        return _ReceiptCube24!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptCube24: ImageVector? = null
