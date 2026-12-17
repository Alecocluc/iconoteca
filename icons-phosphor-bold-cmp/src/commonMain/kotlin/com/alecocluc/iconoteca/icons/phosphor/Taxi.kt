package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Taxi: ImageVector
    get() {
        if (_Taxi != null) {
            return _Taxi!!
        }
        _Taxi = ImageVector.Builder(
            name = "Taxi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 112f)
                horizontalLineToRelative(-9.45f)
                lineTo(204.46f, 65.18f)
                arcTo(19.93f, 19.93f, 0f, false, false, 187.63f, 56f)
                horizontalLineTo(168.12f)
                lineToRelative(-11f, -27.43f)
                arcTo(19.9f, 19.9f, 0f, false, false, 138.58f, 16f)
                horizontalLineTo(117.42f)
                arcTo(19.9f, 19.9f, 0f, false, false, 98.85f, 28.57f)
                lineTo(87.88f, 56f)
                horizontalLineTo(68.37f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -16.83f, 9.19f)
                lineTo(21.45f, 112f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(60f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(184f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(136f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(120.12f, 40f)
                horizontalLineToRelative(15.76f)
                lineToRelative(6.4f, 16f)
                horizontalLineTo(113.72f)
                close()
                moveTo(70.55f, 80f)
                horizontalLineToRelative(114.9f)
                lineTo(206f, 112f)
                horizontalLineTo(50f)
                close()
                moveTo(56f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(184f)
                horizontalLineTo(56f)
                close()
                moveToRelative(144f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(16f, -40f)
                horizontalLineTo(40f)
                verticalLineTo(136f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Taxi!!
    }

@Suppress("ObjectPropertyName")
private var _Taxi: ImageVector? = null
