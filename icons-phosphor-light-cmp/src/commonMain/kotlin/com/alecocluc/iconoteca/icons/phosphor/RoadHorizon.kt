package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RoadHorizon: ImageVector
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
                moveTo(234.94f, 197.23f)
                arcToRelative(6f, 6f, 0f, false, true, -8.17f, -2.29f)
                lineTo(156.49f, 70f)
                horizontalLineTo(134f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(70f)
                horizontalLineTo(99.51f)
                lineTo(29.23f, 194.94f)
                arcToRelative(6f, 6f, 0f, true, true, -10.46f, -5.88f)
                lineTo(85.74f, 70f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(170.26f)
                lineToRelative(67f, 119.06f)
                arcTo(6f, 6f, 0f, false, true, 234.94f, 197.23f)
                close()
                moveTo(128f, 114f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(120f)
                arcTo(6f, 6f, 0f, false, false, 128f, 114f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(176f)
                arcTo(6f, 6f, 0f, false, false, 128f, 170f)
                close()
            }
        }.build()
        return _RoadHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _RoadHorizon: ImageVector? = null
