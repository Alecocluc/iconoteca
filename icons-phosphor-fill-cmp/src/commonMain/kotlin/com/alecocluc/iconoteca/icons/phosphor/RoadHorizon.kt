package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.RoadHorizon: ImageVector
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
            ) {
                moveTo(239f, 188.08f)
                lineTo(173.68f, 72f)
                horizontalLineToRelative(58f)
                arcTo(8.17f, 8.17f, 0f, false, false, 240f, 64.53f)
                arcTo(8f, 8f, 0f, false, false, 232f, 56f)
                horizontalLineTo(24.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 16f, 63.47f)
                arcTo(8f, 8f, 0f, false, false, 24f, 72f)
                horizontalLineTo(82.32f)
                lineTo(17f, 188.08f)
                arcToRelative(8f, 8f, 0f, false, false, 1.17f, 9.43f)
                arcToRelative(8.24f, 8.24f, 0f, false, false, 6f, 2.49f)
                horizontalLineTo(116f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(176.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(91.77f)
                arcToRelative(8.24f, 8.24f, 0f, false, false, 6f, -2.49f)
                arcTo(8f, 8f, 0f, false, false, 239f, 188.08f)
                close()
                moveTo(136f, 140f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(124f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(0f, -52f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _RoadHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _RoadHorizon: ImageVector? = null
