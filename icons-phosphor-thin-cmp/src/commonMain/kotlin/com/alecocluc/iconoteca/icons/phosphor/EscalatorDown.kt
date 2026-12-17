package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EscalatorDown: ImageVector
    get() {
        if (_EscalatorDown != null) {
            return _EscalatorDown!!
        }
        _EscalatorDown = ImageVector.Builder(
            name = "EscalatorDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(173.17f, 82.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(196f, 94.34f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(94.34f)
                lineToRelative(17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                close()
                moveTo(236f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(171.5f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, -8.82f, -3.86f)
                lineTo(71.44f, 109.29f)
                arcTo(4f, 4f, 0f, false, false, 68.5f, 108f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, true, 20f, 96f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 32f, 44f)
                horizontalLineTo(84.5f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 8.82f, 3.86f)
                lineToRelative(91.24f, 98.85f)
                arcTo(4f, 4f, 0f, false, false, 187.5f, 148f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 160f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(187.5f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, -8.82f, -3.86f)
                lineTo(87.44f, 53.29f)
                arcTo(4f, 4f, 0f, false, false, 84.5f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(68.5f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 8.82f, 3.86f)
                lineToRelative(91.24f, 98.85f)
                arcTo(4f, 4f, 0f, false, false, 171.5f, 204f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _EscalatorDown!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorDown: ImageVector? = null
