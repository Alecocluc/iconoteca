package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReceiptMoney16: ImageVector
    get() {
        if (_ReceiptMoney16 != null) {
            return _ReceiptMoney16!!
        }
        _ReceiptMoney16 = ImageVector.Builder(
            name = "ReceiptMoney16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 2f)
                curveTo(3.78f, 2f, 3f, 2.78f, 3f, 3.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.75f)
                curveToRelative(0f, 0.17f, -0.02f, 0.34f, -0.05f, 0.5f)
                horizontalLineToRelative(1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.75f)
                curveTo(12f, 2.78f, 11.22f, 2f, 10.25f, 2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(8.5f, 8f)
                curveToRelative(0.34f, 0f, 0.67f, 0.07f, 0.96f, 0.2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 7.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3.5f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-2f)
                close()
                moveTo(5.5f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(4.5f, 5f)
                curveTo(10f, 9.67f, 9.33f, 9f, 8.5f, 9f)
                horizontalLineToRelative(-6f)
                curveTo(1.67f, 9f, 1f, 9.67f, 1f, 10.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-1f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(8.5f, 10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.5f, 10f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-6.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(4f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _ReceiptMoney16!!
    }

@Suppress("ObjectPropertyName")
private var _ReceiptMoney16: ImageVector? = null
