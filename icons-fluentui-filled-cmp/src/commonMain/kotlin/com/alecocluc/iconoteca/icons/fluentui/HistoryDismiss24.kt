package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HistoryDismiss24: ImageVector
    get() {
        if (_HistoryDismiss24 != null) {
            return _HistoryDismiss24!!
        }
        _HistoryDismiss24 = ImageVector.Builder(
            name = "HistoryDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(7f, 7f, 0f, false, true, 6.95f, 6.16f)
                curveToRelative(0.74f, 0.17f, 1.43f, 0.47f, 2.05f, 0.86f)
                verticalLineTo(12f)
                arcTo(9f, 9f, 0f, false, false, 7f, 4.52f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-0.6f)
                curveToRelative(1.05f, -0.64f, 2.28f, -1f, 3.6f, -1f)
                close()
                moveToRelative(0.81f, 8f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 2.48f, -1.61f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, -0.39f)
                horizontalLineTo(13f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.81f)
                close()
                moveToRelative(-0.79f, 8f)
                curveToRelative(-0.4f, -0.62f, -0.69f, -1.31f, -0.86f, -2.05f)
                arcToRelative(7f, 7f, 0f, false, true, -6.1f, -7.83f)
                arcToRelative(1f, 1f, 0f, true, false, -1.99f, -0.24f)
                arcTo(9f, 9f, 0f, false, false, 12f, 21f)
                horizontalLineToRelative(0.02f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _HistoryDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss24: ImageVector? = null
