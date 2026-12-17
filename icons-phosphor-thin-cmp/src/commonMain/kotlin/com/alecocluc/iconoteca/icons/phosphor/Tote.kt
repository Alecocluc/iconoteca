package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tote: ImageVector
    get() {
        if (_Tote != null) {
            return _Tote!!
        }
        _Tote = ImageVector.Builder(
            name = "Tote",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 72.06f)
                arcTo(12.11f, 12.11f, 0f, false, false, 223.92f, 68f)
                horizontalLineTo(172f)
                verticalLineTo(64f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(32.08f)
                arcTo(12.11f, 12.11f, 0f, false, false, 23f, 72.06f)
                arcToRelative(12f, 12f, 0f, false, false, -2.94f, 9.35f)
                lineToRelative(14.26f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 10.59f)
                horizontalLineTo(209.67f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -10.59f)
                lineToRelative(14.26f, -120f)
                arcTo(12f, 12f, 0f, false, false, 233f, 72.06f)
                close()
                moveTo(92f, 64f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                close()
                moveTo(228f, 80.46f)
                lineToRelative(-14.25f, 120f)
                arcToRelative(4f, 4f, 0f, false, true, -4.05f, 3.54f)
                horizontalLineTo(46.33f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -3.54f)
                lineTo(28f, 80.46f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, 1f, -3.09f)
                arcTo(4.08f, 4.08f, 0f, false, true, 32.08f, 76f)
                horizontalLineTo(84f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(51.92f)
                arcTo(4.08f, 4.08f, 0f, false, true, 227f, 77.37f)
                arcTo(3.9f, 3.9f, 0f, false, true, 228f, 80.46f)
                close()
            }
        }.build()
        return _Tote!!
    }

@Suppress("ObjectPropertyName")
private var _Tote: ImageVector? = null
