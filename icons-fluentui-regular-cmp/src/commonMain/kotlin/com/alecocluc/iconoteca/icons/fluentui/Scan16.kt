package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Scan16: ImageVector
    get() {
        if (_Scan16 != null) {
            return _Scan16!!
        }
        _Scan16 = ImageVector.Builder(
            name = "Scan16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.68f, 4.26f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 3.88f, -1.23f)
                lineTo(6.29f, 6.96f)
                lineTo(6.27f, 7f)
                lineTo(4.68f, 4.26f)
                close()
                moveToRelative(-0.7f, 0.77f)
                lineTo(6.27f, 9f)
                horizontalLineTo(3.1f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 0.88f, -3.97f)
                close()
                moveTo(6.27f, 9f)
                close()
                moveTo(8f, 6f)
                lineToRelative(1.58f, -2.74f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 3f, 2.74f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-0.87f, 1.5f)
                lineToRelative(0.02f, -0.02f)
                arcTo(1f, 1f, 0f, false, true, 8.87f, 8.5f)
                lineToRelative(-0.02f, 0.02f)
                arcTo(1f, 1f, 0f, false, true, 7.13f, 7.5f)
                close()
                moveToRelative(2.6f, -0.5f)
                horizontalLineToRelative(3.17f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -0.88f, 3.97f)
                lineTo(9.73f, 7f)
                close()
                moveToRelative(0f, 2f)
                lineToRelative(1.59f, 2.74f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -3.88f, 1.23f)
                lineToRelative(2.27f, -3.93f)
                lineToRelative(0.02f, -0.04f)
                close()
                moveTo(8f, 10f)
                lineToRelative(-1.58f, 2.74f)
                arcToRelative(5.01f, 5.01f, 0f, false, true, -3f, -2.74f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(1.73f, 5f)
                close()
            }
        }.build()
        return _Scan16!!
    }

@Suppress("ObjectPropertyName")
private var _Scan16: ImageVector? = null
