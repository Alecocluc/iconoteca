package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HistoryDismiss48: ImageVector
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
                moveTo(24f, 9f)
                arcToRelative(15f, 15f, 0f, false, true, 14.94f, 13.6f)
                curveToRelative(1.09f, 0.35f, 2.12f, 0.84f, 3.06f, 1.44f)
                verticalLineTo(24f)
                arcToRelative(18f, 18f, 0f, false, false, -30f, -13.42f)
                verticalLineTo(7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-3.7f)
                curveToRelative(2.68f, -2.48f, 6.26f, -4f, 10.2f, -4f)
                close()
                moveToRelative(2.7f, 16f)
                arcToRelative(12.96f, 12.96f, 0f, false, true, 4.88f, -2.54f)
                arcTo(1.5f, 1.5f, 0f, false, false, 30.5f, 22f)
                horizontalLineTo(25f)
                verticalLineToRelative(-7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.2f)
                close()
                moveToRelative(-2.66f, 17f)
                curveToRelative(-0.6f, -0.94f, -1.09f, -1.97f, -1.43f, -3.06f)
                arcTo(15f, 15f, 0f, false, true, 9.17f, 21.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.96f, -0.46f)
                arcTo(18f, 18f, 0f, false, false, 24f, 42f)
                horizontalLineToRelative(0.03f)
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
