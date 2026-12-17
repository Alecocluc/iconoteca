package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ApprovalsApp16: ImageVector
    get() {
        if (_ApprovalsApp16 != null) {
            return _ApprovalsApp16!!
        }
        _ApprovalsApp16 = ImageVector.Builder(
            name = "ApprovalsApp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF0067BF), start = Offset(1.55f, 1.23f), end = Offset(5.94f, 17.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.57f, 0.24f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.14f, 1.14f)
                lineToRelative(0.73f, 0.72f)
                horizontalLineTo(8f)
                arcToRelative(6.45f, 6.45f, 0f, true, false, 6.45f, 6.45f)
                arcToRelative(0.8f, 0.8f, 0f, true, false, -1.61f, 0f)
                arcTo(4.84f, 4.84f, 0f, true, true, 8f, 3.72f)
                horizontalLineToRelative(0.25f)
                lineToRelative(-0.82f, 0.81f)
                arcToRelative(0.8f, 0.8f, 0f, true, false, 1.14f, 1.14f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 0f, -1.14f)
                lineTo(8.57f, 0.24f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF42B870), 1f to Color(0xFF309C61), start = Offset(10.89f, 6.56f), end = Offset(5f, 9.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.61f, 5.81f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, 1.14f)
                lineToRelative(-3.47f, 3.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.14f, 0f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(0.8f, 0.8f, 0f, true, true, 1.14f, -1.14f)
                lineToRelative(0.73f, 0.73f)
                lineToRelative(2.9f, -2.9f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.14f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp16!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp16: ImageVector? = null
