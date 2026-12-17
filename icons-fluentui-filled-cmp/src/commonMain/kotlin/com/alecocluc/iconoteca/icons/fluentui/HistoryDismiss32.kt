package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HistoryDismiss32: ImageVector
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
                moveTo(16f, 5.5f)
                curveToRelative(5.35f, 0f, 9.76f, 4f, 10.42f, 9.17f)
                arcTo(9f, 9f, 0f, false, true, 29f, 16.3f)
                verticalLineTo(16f)
                arcTo(13f, 13f, 0f, false, false, 7.5f, 6.16f)
                verticalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(9.2f)
                curveToRelative(1.83f, -1.56f, 4.2f, -2.5f, 6.8f, -2.5f)
                close()
                moveToRelative(0.77f, 11f)
                arcToRelative(8.98f, 8.98f, 0f, false, true, 4.58f, -2.35f)
                curveToRelative(-0.18f, -0.1f, -0.38f, -0.15f, -0.6f, -0.15f)
                horizontalLineTo(17f)
                verticalLineTo(9.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(1.02f)
                close()
                moveTo(16.3f, 29f)
                arcToRelative(9f, 9f, 0f, false, true, -1.62f, -2.58f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -9.15f, -11.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.15f)
                lineTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, false, false, 13.29f, 13f)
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
