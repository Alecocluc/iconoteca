package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HistoryDismiss20: ImageVector
    get() {
        if (_HistoryDismiss20 != null) {
            return _HistoryDismiss20!!
        }
        _HistoryDismiss20 = ImageVector.Builder(
            name = "HistoryDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, 5.95f, 5.2f)
                curveToRelative(0.36f, 0.1f, 0.7f, 0.23f, 1.04f, 0.4f)
                arcTo(7f, 7f, 0f, false, false, 5f, 5.1f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.53f)
                curveToRelative(1.1f, -1.23f, 2.7f, -2f, 4.47f, -2f)
                close()
                moveToRelative(0.26f, 7f)
                curveToRelative(0.31f, -0.38f, 0.67f, -0.72f, 1.08f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.76f)
                close()
                moveToRelative(-0.67f, 5.99f)
                curveToRelative(-0.16f, -0.33f, -0.3f, -0.68f, -0.4f, -1.04f)
                arcToRelative(6f, 6f, 0f, false, true, -5.17f, -6.41f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.08f)
                arcTo(7f, 7f, 0f, false, false, 9.59f, 17f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _HistoryDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss20: ImageVector? = null
