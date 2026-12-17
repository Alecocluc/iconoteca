package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Handbag: ImageVector
    get() {
        if (_Handbag != null) {
            return _Handbag!!
        }
        _Handbag = ImageVector.Builder(
            name = "Handbag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.92f, 198.59f)
                lineToRelative(-14.26f, -120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -10.59f)
                horizontalLineTo(172f)
                verticalLineTo(64f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(46.33f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 10.59f)
                lineToRelative(-14.26f, 120f)
                arcTo(12f, 12f, 0f, false, false, 23f, 207.94f)
                arcTo(12.11f, 12.11f, 0f, false, false, 32.08f, 212f)
                horizontalLineTo(223.92f)
                arcToRelative(12.11f, 12.11f, 0f, false, false, 9.06f, -4.06f)
                arcTo(12f, 12f, 0f, false, false, 235.92f, 198.59f)
                close()
                moveTo(92f, 64f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                close()
                moveTo(227f, 202.63f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, -3.08f, 1.37f)
                horizontalLineTo(32.08f)
                arcTo(4.08f, 4.08f, 0f, false, true, 29f, 202.63f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -1f, -3.09f)
                lineToRelative(14.25f, -120f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -3.54f)
                horizontalLineTo(84f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(37.67f)
                arcToRelative(4f, 4f, 0f, false, true, 4.05f, 3.54f)
                lineToRelative(14.25f, 120f)
                arcTo(3.9f, 3.9f, 0f, false, true, 227f, 202.63f)
                close()
            }
        }.build()
        return _Handbag!!
    }

@Suppress("ObjectPropertyName")
private var _Handbag: ImageVector? = null
