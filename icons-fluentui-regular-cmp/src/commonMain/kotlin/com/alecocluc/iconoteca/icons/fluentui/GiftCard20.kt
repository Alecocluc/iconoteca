package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftCard20: ImageVector
    get() {
        if (_GiftCard20 != null) {
            return _GiftCard20!!
        }
        _GiftCard20 = ImageVector.Builder(
            name = "GiftCard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(3f, 10f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4.3f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 10f)
                horizontalLineTo(3f)
                close()
                moveToRelative(1.27f, -1f)
                arcTo(2f, 2f, 0f, false, true, 7f, 6.27f)
                verticalLineTo(5f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 5f, 3f, 5.78f, 3f, 6.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.27f)
                close()
                moveTo(6f, 9f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                close()
                moveToRelative(2f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                close()
                moveToRelative(2.73f, 1f)
                horizontalLineTo(17f)
                verticalLineTo(6.75f)
                curveTo(17f, 5.78f, 16.22f, 5f, 15.25f, 5f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, true, 10.73f, 9f)
                close()
                moveToRelative(-2.02f, 1f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 10.71f)
                verticalLineTo(15f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(10f)
                horizontalLineTo(8.7f)
                close()
            }
        }.build()
        return _GiftCard20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard20: ImageVector? = null
