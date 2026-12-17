package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EscalatorUp: ImageVector
    get() {
        if (_EscalatorUp != null) {
            return _EscalatorUp!!
        }
        _EscalatorUp = ImageVector.Builder(
            name = "EscalatorUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 44f)
                horizontalLineTo(171.5f)
                arcToRelative(12f, 12f, 0f, false, false, -8.81f, 3.86f)
                lineTo(71.44f, 146.71f)
                arcTo(4f, 4f, 0f, false, true, 68.5f, 148f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(84.5f)
                arcToRelative(12f, 12f, 0f, false, false, 8.81f, -3.86f)
                lineToRelative(91.25f, -98.85f)
                arcTo(4f, 4f, 0f, false, true, 187.5f, 108f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                close()
                moveToRelative(4f, 52f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(187.5f)
                arcToRelative(12f, 12f, 0f, false, false, -8.81f, 3.86f)
                lineTo(87.44f, 202.71f)
                arcTo(4f, 4f, 0f, false, true, 84.5f, 204f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(68.5f)
                arcToRelative(12f, 12f, 0f, false, false, 8.81f, -3.86f)
                lineToRelative(91.25f, -98.85f)
                arcTo(4f, 4f, 0f, false, true, 171.5f, 52f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-1.17f, 77.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(204f, 161.66f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(161.66f)
                lineToRelative(-17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
            }
        }.build()
        return _EscalatorUp!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorUp: ImageVector? = null
