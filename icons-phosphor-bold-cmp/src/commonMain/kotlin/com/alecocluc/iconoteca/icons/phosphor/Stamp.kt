package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stamp: ImageVector
    get() {
        if (_Stamp != null) {
            return _Stamp!!
        }
        _Stamp = ImageVector.Builder(
            name = "Stamp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 224f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 224f)
                close()
                moveToRelative(0f, -80f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(144f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineTo(99.48f)
                lineTo(84.81f, 55.54f)
                arcTo(36f, 36f, 0f, false, true, 120f, 12f)
                horizontalLineToRelative(16f)
                arcToRelative(36f, 36f, 0f, false, true, 35.2f, 43.54f)
                lineTo(156.52f, 124f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 144f)
                close()
                moveTo(124f, 124f)
                horizontalLineToRelative(8f)
                lineToRelative(15.74f, -73.49f)
                arcTo(12f, 12f, 0f, false, false, 136f, 36f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -11.73f, 14.51f)
                close()
                moveToRelative(80f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(24f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Stamp!!
    }

@Suppress("ObjectPropertyName")
private var _Stamp: ImageVector? = null
