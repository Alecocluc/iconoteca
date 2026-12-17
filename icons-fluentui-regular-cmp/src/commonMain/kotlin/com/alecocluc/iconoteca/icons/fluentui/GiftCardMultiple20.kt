package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCardMultiple20: ImageVector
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
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 15f)
                horizontalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16f, 12.25f)
                verticalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.25f, 4f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(3f, 12.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(3.3f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(7f, 10.71f)
                verticalLineTo(14f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 14f, 3f, 13.22f, 3f, 12.25f)
                close()
                moveTo(3f, 9f)
                verticalLineTo(6.75f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, false, 4.27f, 9f)
                horizontalLineTo(3f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, -3f, -1.73f)
                verticalLineTo(5f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(-4.27f)
                arcTo(2f, 2f, 0f, false, false, 11f, 8f)
                close()
                moveToRelative(-0.65f, 3.65f)
                lineTo(8.71f, 10f)
                horizontalLineTo(15f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.3f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
                moveTo(6.75f, 17f)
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
