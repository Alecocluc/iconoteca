package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ApprovalsApp24: ImageVector
    get() {
        if (_ApprovalsApp24 != null) {
            return _ApprovalsApp24!!
        }
        _ApprovalsApp24 = ImageVector.Builder(
            name = "ApprovalsApp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(3.25f, 3.17f), end = Offset(9.25f, 25.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.74f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.41f, 1.4f)
                lineToRelative(0.69f, 0.7f)
                arcToRelative(8.79f, 8.79f, 0f, true, false, 8.8f, 8.78f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(6.79f, 6.79f, 0f, true, true, -6.8f, -6.78f)
                lineToRelative(-0.69f, 0.68f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 1.42f)
                lineToRelative(2.4f, -2.4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.4f, -2.4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF309C61), start = Offset(16.02f, 10.43f), end = Offset(7.89f, 14.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.94f, 9.48f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-4.8f, 4.79f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.41f)
                lineToRelative(1.1f, 1.09f)
                lineToRelative(4.08f, -4.09f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp24!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp24: ImageVector? = null
