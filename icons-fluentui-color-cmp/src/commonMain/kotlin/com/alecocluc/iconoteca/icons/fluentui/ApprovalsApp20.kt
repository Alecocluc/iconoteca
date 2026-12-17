package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ApprovalsApp20: ImageVector
    get() {
        if (_ApprovalsApp20 != null) {
            return _ApprovalsApp20!!
        }
        _ApprovalsApp20 = ImageVector.Builder(
            name = "ApprovalsApp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(2f, 2.39f), end = Offset(6.86f, 20.81f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.2f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(0.3f, 0.31f)
                arcTo(7.5f, 7.5f, 0f, true, false, 17f, 10.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -5.93f, -5.48f)
                lineToRelative(-0.28f, 0.27f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-2f, -2f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF309C61), start = Offset(12.83f, 8.2f), end = Offset(6.04f, 11.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.7f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(0.8f, 0.79f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp20!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp20: ImageVector? = null
