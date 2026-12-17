package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ApprovalsApp32: ImageVector
    get() {
        if (_ApprovalsApp32 != null) {
            return _ApprovalsApp32!!
        }
        _ApprovalsApp32 = ImageVector.Builder(
            name = "ApprovalsApp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(3f, 2.76f), end = Offset(12.13f, 35.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.7f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineTo(15.6f, 5f)
                arcTo(13f, 13f, 0f, true, false, 29f, 18f)
                verticalLineToRelative(-0.08f)
                arcToRelative(0.94f, 0.94f, 0f, false, false, -0.96f, -0.92f)
                horizontalLineToRelative(-0.08f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.96f, 1f)
                arcTo(11f, 11f, 0f, true, true, 15.58f, 7f)
                lineToRelative(-2.29f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-4f, -4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF309C61), start = Offset(22.66f, 13.4f), end = Offset(9.08f, 20.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22.7f, 14.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(16f, 18.58f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(6f, -6f)
                close()
            }
        }.build()
        return _ApprovalsApp32!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp32: ImageVector? = null
