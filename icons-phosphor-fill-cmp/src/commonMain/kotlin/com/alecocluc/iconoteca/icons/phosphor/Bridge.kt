package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 160f)
                horizontalLineToRelative(-8f)
                verticalLineTo(120.5f)
                curveToRelative(1.63f, 0.81f, 3.29f, 1.57f, 5f, 2.26f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, -14.83f)
                arcTo(55.78f, 55.78f, 0f, false, true, 200f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcTo(56f, 56f, 0f, false, true, 72f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(55.78f, 55.78f, 0f, false, true, -35f, 51.93f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, 14.83f)
                curveToRelative(1.71f, -0.69f, 3.37f, -1.45f, 5f, -2.26f)
                verticalLineTo(160f)
                horizontalLineTo(24.6f)
                curveToRelative(-6.31f, 0f, -8.6f, 4.78f, -8.6f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(184f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(72f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(107.35f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(131.35f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(131.35f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(107.35f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(0f, -50.2f)
                verticalLineToRelative(-0.46f)
                lineToRelative(0.41f, 0.51f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null
