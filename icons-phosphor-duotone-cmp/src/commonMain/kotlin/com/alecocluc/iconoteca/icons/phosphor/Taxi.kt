package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Taxi: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 184f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveTo(32f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineTo(32f)
                close()
                moveTo(194.3f, 68f)
                arcToRelative(8f, 8f, 0f, false, false, -6.94f, -4f)
                horizontalLineTo(68.64f)
                arcToRelative(8f, 8f, 0f, false, false, -6.94f, 4f)
                lineTo(32f, 120f)
                horizontalLineTo(224f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 112f)
                horizontalLineTo(228.64f)
                lineTo(201.25f, 64.06f)
                arcTo(16f, 16f, 0f, false, false, 187.36f, 56f)
                horizontalLineTo(165.42f)
                lineToRelative(-12f, -29.94f)
                arcTo(15.93f, 15.93f, 0f, false, false, 138.58f, 16f)
                horizontalLineTo(117.42f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -14.86f, 10.06f)
                lineTo(90.58f, 56f)
                horizontalLineTo(68.64f)
                arcToRelative(16f, 16f, 0f, false, false, -13.89f, 8.06f)
                lineTo(27.36f, 112f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(128f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(117.42f, 32f)
                horizontalLineToRelative(21.16f)
                lineToRelative(9.6f, 24f)
                horizontalLineTo(107.82f)
                close()
                moveTo(68.64f, 72f)
                horizontalLineTo(187.36f)
                lineToRelative(22.85f, 40f)
                horizontalLineTo(45.79f)
                close()
                moveTo(64f, 208f)
                horizontalLineTo(40f)
                verticalLineTo(192f)
                horizontalLineTo(64f)
                close()
                moveToRelative(128f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(40f)
                verticalLineTo(128f)
                horizontalLineTo(216f)
                close()
                moveTo(56f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, true, 56f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                arcTo(8f, 8f, 0f, false, true, 168f, 152f)
                close()
            }
        }.build()
        return _Taxi!!
    }

@Suppress("ObjectPropertyName")
private var _Taxi: ImageVector? = null
