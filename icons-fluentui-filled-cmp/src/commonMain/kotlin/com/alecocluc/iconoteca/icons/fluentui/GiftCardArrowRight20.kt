package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCardArrowRight20: ImageVector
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
                moveTo(7f, 2f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 4.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.27f)
                arcTo(2f, 2f, 0f, false, true, 7f, 4.27f)
                verticalLineTo(2f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(3.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 14f)
                horizontalLineTo(7f)
                verticalLineTo(8.7f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 8f)
                horizontalLineTo(2f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineToRelative(1.02f)
                arcTo(5.5f, 5.5f, 0f, false, true, 18f, 10.26f)
                verticalLineTo(8f)
                horizontalLineTo(8.7f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.71f)
                verticalLineTo(14f)
                close()
                moveToRelative(10f, -7f)
                horizontalLineToRelative(-7.27f)
                arcTo(2f, 2f, 0f, false, false, 8f, 4.27f)
                verticalLineTo(2f)
                horizontalLineToRelative(7.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 4.75f)
                verticalLineTo(7f)
                close()
                moveTo(8f, 7f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, 1f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 7f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 1f, -1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(12f, 7.5f)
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
