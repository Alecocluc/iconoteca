package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Pulse: ImageVector
    get() {
        if (_Pulse != null) {
            return _Pulse!!
        }
        _Pulse = ImageVector.Builder(
            name = "Pulse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(-8f, 96f)
                horizontalLineTo(188.64f)
                lineTo(159f, 188f)
                arcToRelative(8f, 8f, 0f, false, true, -6.95f, 4f)
                horizontalLineToRelative(-0.46f)
                arcToRelative(8f, 8f, 0f, false, true, -6.89f, -4.84f)
                lineTo(103f, 89.92f)
                lineTo(79f, 132f)
                arcToRelative(8f, 8f, 0f, false, true, -7f, 4f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(67.36f)
                lineTo(97.05f, 68f)
                arcToRelative(8f, 8f, 0f, false, true, 14.3f, 0.82f)
                lineTo(153f, 166.08f)
                lineToRelative(24f, -42.05f)
                arcToRelative(8f, 8f, 0f, false, true, 6.95f, -4f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _Pulse!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse: ImageVector? = null
