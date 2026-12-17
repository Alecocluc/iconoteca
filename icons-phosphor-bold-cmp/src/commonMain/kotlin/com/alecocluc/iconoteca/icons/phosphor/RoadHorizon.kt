package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RoadHorizon: ImageVector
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
                moveTo(237.88f, 202.46f)
                arcToRelative(12f, 12f, 0f, false, true, -16.34f, -4.58f)
                lineTo(153f, 76f)
                horizontalLineTo(140f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(103f)
                lineTo(34.46f, 197.88f)
                arcToRelative(12f, 12f, 0f, true, true, -20.92f, -11.76f)
                lineTo(75.48f, 76f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(180.52f)
                lineToRelative(61.94f, 110.12f)
                arcTo(12f, 12f, 0f, false, true, 237.88f, 202.46f)
                close()
                moveTo(128f, 108f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(120f)
                arcTo(12f, 12f, 0f, false, false, 128f, 108f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(176f)
                arcTo(12f, 12f, 0f, false, false, 128f, 164f)
                close()
            }
        }.build()
        return _RoadHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _RoadHorizon: ImageVector? = null
