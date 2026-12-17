package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RoadHorizon: ImageVector
    get() {
        if (_RoadHorizon != null) {
            return _RoadHorizon!!
        }
        _RoadHorizon = ImageVector.Builder(
            name = "RoadHorizon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 192f)
                horizontalLineTo(24f)
                lineTo(96f, 64f)
                horizontalLineToRelative(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.92f, 199f)
                arcTo(8f, 8f, 0f, false, true, 225f, 195.92f)
                lineTo(155.32f, 72f)
                horizontalLineTo(136f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(100.68f)
                lineTo(31f, 195.92f)
                arcTo(8f, 8f, 0f, false, true, 17f, 188.08f)
                lineTo(82.32f, 72f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(173.68f)
                lineTo(239f, 188.08f)
                arcTo(8f, 8f, 0f, false, true, 235.92f, 199f)
                close()
                moveTo(128f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 128f, 112f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                arcTo(8f, 8f, 0f, false, false, 128f, 168f)
                close()
            }
        }.build()
        return _RoadHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _RoadHorizon: ImageVector? = null
