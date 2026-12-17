package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HistoryDismiss28: ImageVector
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
                moveTo(14f, 5f)
                curveToRelative(-2.14f, 0f, -4.11f, 0.75f, -5.66f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1.01f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1.51f)
                arcToRelative(11f, 11f, 0f, false, true, 17.99f, 8.98f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -2f, -1.07f)
                arcTo(9f, 9f, 0f, false, false, 14f, 5f)
                close()
                moveToRelative(-0.58f, 17.98f)
                curveToRelative(0.26f, 0.73f, 0.62f, 1.4f, 1.07f, 2f)
                curveToRelative(-0.16f, 0.02f, -0.33f, 0.02f, -0.49f, 0.02f)
                arcTo(11f, 11f, 0f, false, true, 3.05f, 12.9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0.2f)
                arcToRelative(9f, 9f, 0f, false, false, 8.38f, 9.88f)
                close()
                moveTo(15.4f, 15f)
                arcToRelative(7.49f, 7.49f, 0f, false, true, 3.24f, -1.77f)
                arcTo(1f, 1f, 0f, false, false, 18f, 13f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1.4f)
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
