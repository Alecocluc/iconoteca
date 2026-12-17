package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 68f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(16f)
                arcTo(12f, 12f, 0f, false, true, 128f, 68f)
                close()
                moveToRelative(48.15f, 127.62f)
                lineToRelative(3.65f, 25.55f)
                arcTo(20f, 20f, 0f, false, true, 160f, 244f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, -19.8f, -22.83f)
                lineToRelative(3.65f, -25.55f)
                arcTo(100.08f, 100.08f, 0f, false, true, 28f, 108f)
                arcTo(12f, 12f, 0f, false, true, 40f, 96f)
                horizontalLineTo(52f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 72f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(96f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcTo(100.08f, 100.08f, 0f, false, true, 176.15f, 195.62f)
                close()
                moveTo(76f, 96f)
                horizontalLineTo(180f)
                verticalLineTo(44f)
                horizontalLineTo(76f)
                close()
                moveToRelative(77.21f, 108.78f)
                arcToRelative(100.3f, 100.3f, 0f, false, true, -50.42f, 0f)
                lineTo(100.61f, 220f)
                horizontalLineToRelative(54.78f)
                close()
                moveTo(203.05f, 120f)
                horizontalLineTo(53f)
                arcToRelative(76f, 76f, 0f, false, false, 150.1f, 0f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
