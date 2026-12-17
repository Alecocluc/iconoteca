package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GiftOpen32: ImageVector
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
                moveTo(21.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0.5f, 8f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
                moveTo(7.45f, 16.1f)
                arcTo(1f, 1f, 0f, false, true, 8f, 17f)
                verticalLineToRelative(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.8f)
                lineToRelative(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, 1.6f)
                lineTo(26f, 19f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6f, 24.5f)
                verticalLineTo(19f)
                lineToRelative(-2.4f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.2f, -1.6f)
                lineToRelative(4f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.05f, -0.1f)
                close()
                moveTo(23f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _GiftOpen32!!
    }

@Suppress("ObjectPropertyName")
private var _GiftOpen32: ImageVector? = null
