package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Stamp: ImageVector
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
                moveTo(220f, 224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 224f)
                close()
                moveToRelative(0f, -80f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(61.37f)
                lineTo(92.63f, 53.87f)
                arcTo(28f, 28f, 0f, false, true, 120f, 20f)
                horizontalLineToRelative(16f)
                arcToRelative(28f, 28f, 0f, false, true, 27.38f, 33.87f)
                lineTo(146.63f, 132f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 144f)
                close()
                moveTo(117.55f, 132f)
                horizontalLineToRelative(20.9f)
                lineToRelative(17.1f, -79.81f)
                arcTo(20f, 20f, 0f, false, false, 136f, 28f)
                horizontalLineTo(120f)
                arcToRelative(20f, 20f, 0f, false, false, -19.56f, 24.19f)
                close()
                moveTo(212f, 144f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _Stamp!!
    }

@Suppress("ObjectPropertyName")
private var _Stamp: ImageVector? = null
