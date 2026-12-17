package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCard20: ImageVector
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
                moveTo(7f, 4f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.27f)
                arcTo(2f, 2f, 0f, false, true, 7f, 6.27f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                close()
                moveToRelative(2.73f, 1f)
                arcTo(2f, 2f, 0f, false, false, 8f, 6.27f)
                verticalLineTo(4f)
                horizontalLineToRelative(7.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(-7.27f)
                close()
                moveToRelative(-2.02f, 1f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 10.71f)
                verticalLineTo(16f)
                horizontalLineToRelative(7.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineTo(10f)
                horizontalLineTo(8.7f)
                close()
                moveTo(7f, 16f)
                verticalLineToRelative(-5.3f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(6.29f, 10f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _GiftCard20!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard20: ImageVector? = null
