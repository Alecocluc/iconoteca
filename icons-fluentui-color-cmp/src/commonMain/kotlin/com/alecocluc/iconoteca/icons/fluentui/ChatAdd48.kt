package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ChatAdd48: ImageVector
    get() {
        if (_ChatAdd48 != null) {
            return _ChatAdd48!!
        }
        _ChatAdd48 = ImageVector.Builder(
            name = "ChatAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(5.43f, 11.5f), end = Offset(40.35f, 71.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, true, -9.53f, 37.59f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(20f, 20f, 0f, false, true, 24f, 4f)
                close()
                moveToRelative(1.25f, 11.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(15.75f, 14.35f), end = Offset(19.07f, 35.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(25.25f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _ChatAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd48: ImageVector? = null
