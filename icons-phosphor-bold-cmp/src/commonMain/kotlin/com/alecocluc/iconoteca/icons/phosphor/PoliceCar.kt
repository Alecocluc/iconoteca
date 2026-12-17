package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PoliceCar: ImageVector
    get() {
        if (_PoliceCar != null) {
            return _PoliceCar!!
        }
        _PoliceCar = ImageVector.Builder(
            name = "PoliceCar",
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
                moveTo(92f, 28f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 28f)
                close()
            }
        }.build()
        return _PoliceCar!!
    }

@Suppress("ObjectPropertyName")
private var _PoliceCar: ImageVector? = null
