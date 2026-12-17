package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCard16: ImageVector
    get() {
        if (_GiftCard16 != null) {
            return _GiftCard16!!
        }
        _GiftCard16 = ImageVector.Builder(
            name = "GiftCard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(12f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                horizontalLineTo(6.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(6f, 8.71f)
                verticalLineTo(12f)
                horizontalLineToRelative(7f)
                close()
                moveTo(7.91f, 7f)
                horizontalLineTo(14f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.91f, 7f)
                close()
                moveTo(6.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.5f, -0.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                close()
                moveTo(5f, 5.09f)
                verticalLineTo(4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 5.09f)
                close()
                moveTo(4.5f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.5f, 0.5f)
                close()
                moveToRelative(-0.2f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.7f)
                lineTo(3.85f, 9.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(4.29f, 8f)
                close()
            }
        }.build()
        return _GiftCard16!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard16: ImageVector? = null
