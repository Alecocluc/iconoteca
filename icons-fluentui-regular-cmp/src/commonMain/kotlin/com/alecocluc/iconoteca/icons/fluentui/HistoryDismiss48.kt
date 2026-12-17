package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HistoryDismiss48: ImageVector
    get() {
        if (_HistoryDismiss48 != null) {
            return _HistoryDismiss48!!
        }
        _HistoryDismiss48 = ImageVector.Builder(
            name = "HistoryDismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.5f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 15.45f, 14.28f)
                curveToRelative(0.9f, 0.33f, 1.76f, 0.76f, 2.55f, 1.26f)
                verticalLineTo(24f)
                arcToRelative(18f, 18f, 0f, false, false, -30.5f, -12.95f)
                verticalLineToRelative(-2.8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(12.6f)
                curveToRelative(2.83f, -3.08f, 6.9f, -5f, 11.4f, -5f)
                close()
                moveToRelative(3.33f, 16f)
                curveToRelative(1.3f, -0.94f, 2.77f, -1.66f, 4.36f, -2.07f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.94f, -0.43f)
                horizontalLineTo(25f)
                verticalLineToRelative(-7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.58f)
                close()
                moveTo(24.04f, 42f)
                curveToRelative(-0.5f, -0.8f, -0.93f, -1.65f, -1.26f, -2.55f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, -14.07f, -18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.47f, -0.4f)
                arcTo(18f, 18f, 0f, false, false, 24f, 42f)
                horizontalLineToRelative(0.04f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(35f, 33.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(33.58f, 35f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(35f, 36.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(36.42f, 35f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _HistoryDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss48: ImageVector? = null
