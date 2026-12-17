package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HistoryDismiss24: ImageVector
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
                moveTo(12f, 4.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.47f, 6.8f)
                curveToRelative(0.54f, 0.18f, 1.06f, 0.42f, 1.53f, 0.72f)
                verticalLineTo(12f)
                arcTo(9f, 9f, 0f, false, false, 6f, 5.3f)
                verticalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.9f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 5.1f, -2f)
                close()
                moveToRelative(0.81f, 8.5f)
                arcToRelative(6.51f, 6.51f, 0f, false, true, 2.13f, -1.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.19f, -0.02f)
                horizontalLineTo(12.5f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.06f)
                close()
                moveToRelative(-0.79f, 8f)
                curveToRelative(-0.3f, -0.47f, -0.54f, -0.99f, -0.72f, -1.53f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -6.72f, -8.58f)
                curveToRelative(0.07f, -0.45f, -0.26f, -0.89f, -0.72f, -0.89f)
                curveToRelative(-0.37f, 0f, -0.7f, 0.26f, -0.76f, 0.62f)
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
