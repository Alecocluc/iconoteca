package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReceiptMoney16: ImageVector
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
                moveTo(3f, 3.75f)
                curveTo(3f, 2.78f, 3.78f, 2f, 4.75f, 2f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-1.55f)
                curveToRelative(0.03f, -0.16f, 0.05f, -0.33f, 0.05f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.54f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.7f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                horizontalLineTo(3f)
                verticalLineTo(3.75f)
                close()
                moveTo(12f, 13f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveTo(5.5f, 5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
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
