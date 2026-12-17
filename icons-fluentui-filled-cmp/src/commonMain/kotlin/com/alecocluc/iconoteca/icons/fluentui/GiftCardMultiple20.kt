package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCardMultiple20: ImageVector
    get() {
        if (_GiftCardMultiple20 != null) {
            return _GiftCardMultiple20!!
        }
        _GiftCardMultiple20 = ImageVector.Builder(
            name = "GiftCardMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.27f)
                arcTo(2f, 2f, 0f, false, false, 4.27f, 9f)
                horizontalLineTo(2f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                close()
                moveTo(2f, 12.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(7f, 10.71f)
                verticalLineTo(15f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 12.25f)
                close()
                moveTo(8f, 15f)
                horizontalLineToRelative(5.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16f, 12.25f)
                verticalLineTo(10f)
                horizontalLineTo(8.7f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 10.71f)
                verticalLineTo(15f)
                close()
                moveToRelative(2.73f, -6f)
                horizontalLineTo(16f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.25f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.27f)
                arcTo(2f, 2f, 0f, false, true, 10.73f, 9f)
                close()
                moveTo(8f, 9f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                horizontalLineTo(8f)
                close()
                moveTo(6f, 9f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                close()
                moveToRelative(0.75f, 8f)
                curveToRelative(-0.85f, 0f, -1.62f, -0.39f, -2.12f, -1f)
                horizontalLineToRelative(8.62f)
                arcTo(3.75f, 3.75f, 0f, false, false, 17f, 12.25f)
                verticalLineTo(6.63f)
                curveToRelative(0.61f, 0.5f, 1f, 1.27f, 1f, 2.12f)
                verticalLineToRelative(3.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 13.25f, 17f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _GiftCardMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCardMultiple20: ImageVector? = null
