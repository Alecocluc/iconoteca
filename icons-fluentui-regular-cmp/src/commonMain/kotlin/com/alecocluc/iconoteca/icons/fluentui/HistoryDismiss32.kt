package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HistoryDismiss32: ImageVector
    get() {
        if (_HistoryDismiss32 != null) {
            return _HistoryDismiss32!!
        }
        _HistoryDismiss32 = ImageVector.Builder(
            name = "HistoryDismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(11f, 11f, 0f, false, true, 10.95f, 9.9f)
                curveToRelative(0.74f, 0.37f, 1.43f, 0.84f, 2.05f, 1.39f)
                verticalLineTo(16f)
                arcTo(13f, 13f, 0f, false, false, 7f, 6.62f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.45f)
                curveToRelative(1.97f, -1.86f, 4.63f, -3f, 7.55f, -3f)
                close()
                moveToRelative(1.34f, 11f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, 4.15f, -1.87f)
                arcTo(1f, 1f, 0f, false, false, 21f, 14f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1.34f)
                close()
                moveTo(16.3f, 29f)
                arcToRelative(9.02f, 9.02f, 0f, false, true, -1.38f, -2.05f)
                arcToRelative(11f, 11f, 0f, false, true, -9.87f, -11.87f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, -0.16f)
                arcTo(13f, 13f, 0f, false, false, 16.28f, 29f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(2.72f, 3.72f)
                lineTo(23f, 21.94f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(21.94f, 23f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(23f, 24.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(24.06f, 23f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
            }
        }.build()
        return _HistoryDismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss32: ImageVector? = null
