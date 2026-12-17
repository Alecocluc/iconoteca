package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RoadHorizon: ImageVector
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
                moveTo(235.49f, 190f)
                arcToRelative(4f, 4f, 0f, false, true, -1.53f, 5.45f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -2f, 0.51f)
                arcToRelative(4f, 4f, 0f, false, true, -3.49f, -2f)
                lineTo(157.66f, 68f)
                horizontalLineTo(132f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(98.34f)
                lineTo(27.49f, 194f)
                arcTo(4f, 4f, 0f, false, true, 24f, 196f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -2f, -0.51f)
                arcTo(4f, 4f, 0f, false, true, 20.51f, 190f)
                lineTo(89.16f, 68f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(166.84f)
                close()
                moveTo(128f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(120f)
                arcTo(4f, 4f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(176f)
                arcTo(4f, 4f, 0f, false, false, 128f, 172f)
                close()
            }
        }.build()
        return _RoadHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _RoadHorizon: ImageVector? = null
