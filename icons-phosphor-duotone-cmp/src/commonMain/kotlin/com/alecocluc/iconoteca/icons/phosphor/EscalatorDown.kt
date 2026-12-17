package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EscalatorDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(171.5f)
                arcToRelative(8f, 8f, 0f, false, true, -5.88f, -2.57f)
                lineTo(74.38f, 106.57f)
                arcTo(8f, 8f, 0f, false, false, 68.5f, 104f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(84.5f)
                arcToRelative(8f, 8f, 0f, false, true, 5.88f, 2.57f)
                lineToRelative(91.24f, 98.86f)
                arcTo(8f, 8f, 0f, false, false, 187.5f, 152f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.34f, 85.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(192f, 84.69f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(84.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveTo(240f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(171.5f)
                arcToRelative(16.06f, 16.06f, 0f, false, true, -11.76f, -5.15f)
                lineTo(68.5f, 112f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, true, 16f, 96f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 32f, 40f)
                horizontalLineTo(84.5f)
                arcToRelative(16.06f, 16.06f, 0f, false, true, 11.76f, 5.15f)
                lineTo(187.5f, 144f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 160f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(187.5f)
                arcToRelative(16.06f, 16.06f, 0f, false, true, -11.76f, -5.15f)
                lineTo(84.5f, 56f)
                horizontalLineTo(32f)
                verticalLineTo(96f)
                horizontalLineTo(68.5f)
                arcToRelative(16.06f, 16.06f, 0f, false, true, 11.76f, 5.15f)
                lineTo(171.5f, 200f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _EscalatorDown!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorDown: ImageVector? = null
