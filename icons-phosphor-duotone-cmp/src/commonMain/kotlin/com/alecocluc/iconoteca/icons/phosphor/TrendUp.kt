package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrendUp: ImageVector
    get() {
        if (_TrendUp != null) {
            return _TrendUp!!
        }
        _TrendUp = ImageVector.Builder(
            name = "TrendUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 56f)
                verticalLineToRelative(64f)
                lineTo(168f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 48f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(188.69f, 88f)
                lineTo(136f, 140.69f)
                lineToRelative(-34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(96f, 123.31f)
                lineToRelative(34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(200f, 99.31f)
                lineToRelative(26.34f, 26.35f)
                arcTo(8f, 8f, 0f, false, false, 240f, 120f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 232f, 48f)
                close()
                moveToRelative(-8f, 52.69f)
                lineTo(187.31f, 64f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _TrendUp!!
    }

@Suppress("ObjectPropertyName")
private var _TrendUp: ImageVector? = null
