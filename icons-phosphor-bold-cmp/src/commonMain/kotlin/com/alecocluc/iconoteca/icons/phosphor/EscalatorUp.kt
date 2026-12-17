package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EscalatorUp: ImageVector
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
                moveTo(224f, 36f)
                horizontalLineTo(171.5f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, -14.69f, 6.43f)
                lineTo(66.75f, 140f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(84.5f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, 14.69f, -6.43f)
                lineTo(189.25f, 116f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 224f, 36f)
                close()
                moveToRelative(-4f, 56f)
                horizontalLineTo(187.5f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, -14.69f, 6.43f)
                lineTo(82.75f, 196f)
                horizontalLineTo(36f)
                verticalLineTo(164f)
                horizontalLineTo(68.5f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, 14.69f, -6.43f)
                lineTo(173.25f, 60f)
                horizontalLineTo(220f)
                close()
                moveToRelative(12.49f, 75.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(212f, 181f)
                verticalLineToRelative(27f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(181f)
                lineToRelative(-3.51f, 3.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(24f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                close()
            }
        }.build()
        return _EscalatorUp!!
    }

@Suppress("ObjectPropertyName")
private var _EscalatorUp: ImageVector? = null
