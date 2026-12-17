package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HistoryDismiss28: ImageVector
    get() {
        if (_HistoryDismiss28 != null) {
            return _HistoryDismiss28!!
        }
        _HistoryDismiss28 = ImageVector.Builder(
            name = "HistoryDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 9.5f, 9.12f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 1.49f, 0.87f)
                lineTo(25f, 14f)
                arcTo(11f, 11f, 0f, false, false, 6.5f, 5.95f)
                verticalLineToRelative(-1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(7.07f)
                curveToRelative(1.74f, -1.85f, 4.2f, -3f, 6.93f, -3f)
                close()
                moveTo(15.4f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.4f, -1.5f)
                horizontalLineToRelative(-3.3f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.65f)
                close()
                moveToRelative(-0.9f, 9.99f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -0.88f, -1.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, -9.05f, -10.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, -0.18f)
                arcTo(11f, 11f, 0f, false, false, 14.5f, 24.99f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.64f, -2.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-2.65f, -2.64f)
                close()
            }
        }.build()
        return _HistoryDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss28: ImageVector? = null
