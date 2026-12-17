package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftOpen32: ImageVector
    get() {
        if (_GiftOpen32 != null) {
            return _GiftOpen32!!
        }
        _GiftOpen32 = ImageVector.Builder(
            name = "GiftOpen32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(8.88f, 16f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 3.33f, 2.25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 22.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 9.02f, -6.5f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineToRelative(3.2f, 2.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, 1.6f)
                lineTo(26f, 19f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 24.5f)
                verticalLineTo(19f)
                lineToRelative(-2.4f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.2f, -1.6f)
                lineToRelative(3.2f, -2.4f)
                arcTo(4f, 4f, 0f, false, true, 8f, 16f)
                horizontalLineToRelative(0.88f)
                close()
                moveTo(24f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-9f, -2f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
            }
        }.build()
        return _GiftOpen32!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen32: ImageVector? = null
