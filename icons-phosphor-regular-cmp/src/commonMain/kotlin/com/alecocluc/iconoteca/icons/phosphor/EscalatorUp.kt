package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.EscalatorUp: ImageVector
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
                moveTo(224f, 40f)
                horizontalLineTo(171.5f)
                arcToRelative(16f, 16f, 0f, false, false, -11.75f, 5.15f)
                lineTo(68.5f, 144f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(84.5f)
                arcToRelative(16f, 16f, 0f, false, false, 11.75f, -5.15f)
                lineTo(187.5f, 112f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 224f, 40f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(187.5f)
                arcToRelative(16f, 16f, 0f, false, false, -11.75f, 5.15f)
                lineTo(84.5f, 200f)
                horizontalLineTo(32f)
                verticalLineTo(160f)
                horizontalLineTo(68.5f)
                arcToRelative(16f, 16f, 0f, false, false, 11.75f, -5.15f)
                lineTo(171.5f, 56f)
                horizontalLineTo(224f)
                close()
                moveToRelative(5.66f, 74.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(208f, 171.31f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(171.31f)
                lineToRelative(-10.34f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                close()
            }
        }.build()
        return _EscalatorUp!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorUp: ImageVector? = null
