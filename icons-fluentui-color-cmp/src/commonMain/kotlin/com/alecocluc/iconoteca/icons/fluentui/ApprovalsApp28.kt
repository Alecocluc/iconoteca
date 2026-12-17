package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ApprovalsApp28: ImageVector
    get() {
        if (_ApprovalsApp28 != null) {
            return _ApprovalsApp28!!
        }
        _ApprovalsApp28 = ImageVector.Builder(
            name = "ApprovalsApp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(3.36f, 3.3f), end = Offset(10.67f, 30.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.37f, 2.13f)
                arcToRelative(0.87f, 0.87f, 0f, true, false, -1.24f, 1.24f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(10.64f, 10.64f, 0f, true, false, 11f, 10.9f)
                arcToRelative(0.88f, 0.88f, 0f, true, false, -1.75f, -0.04f)
                arcToRelative(8.89f, 8.89f, 0f, true, true, -9.24f, -9.11f)
                lineToRelative(-1.5f, 1.51f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 1.23f, 1.24f)
                lineToRelative(3f, -3f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, -1.24f)
                lineToRelative(-3f, -3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF309C61), start = Offset(18.34f, 12.22f), end = Offset(6.74f, 17.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.37f, 12.13f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, -1.24f, 0f)
                lineToRelative(-4.63f, 4.63f)
                lineToRelative(-1.63f, -1.63f)
                arcToRelative(0.88f, 0.88f, 0f, true, false, -1.24f, 1.24f)
                lineToRelative(2.25f, 2.25f)
                curveToRelative(0.34f, 0.34f, 0.9f, 0.34f, 1.24f, 0f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, -1.24f)
                close()
            }
        }.build()
        return _ApprovalsApp28!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp28: ImageVector? = null
