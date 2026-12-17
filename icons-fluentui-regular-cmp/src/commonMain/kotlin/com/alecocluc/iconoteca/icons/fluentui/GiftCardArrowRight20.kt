package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCardArrowRight20: ImageVector
    get() {
        if (_GiftCardArrowRight20 != null) {
            return _GiftCardArrowRight20!!
        }
        _GiftCardArrowRight20 = ImageVector.Builder(
            name = "GiftCardArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 2f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 4.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.65f)
                verticalLineTo(8f)
                horizontalLineTo(8.7f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.2f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(4.75f, 3f)
                curveTo(3.78f, 3f, 3f, 3.78f, 3f, 4.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, true, 7f, 4.27f)
                verticalLineTo(3f)
                horizontalLineTo(4.75f)
                close()
                moveTo(8f, 3f)
                verticalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, true, 10.73f, 7f)
                horizontalLineTo(17f)
                verticalLineTo(4.75f)
                curveTo(17f, 3.78f, 16.22f, 3f, 15.25f, 3f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7f)
                verticalLineTo(8.7f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(16f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _GiftCardArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCardArrowRight20: ImageVector? = null
