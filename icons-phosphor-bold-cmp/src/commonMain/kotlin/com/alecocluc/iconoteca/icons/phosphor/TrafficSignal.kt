package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrafficSignal: ImageVector
    get() {
        if (_TrafficSignal != null) {
            return _TrafficSignal!!
        }
        _TrafficSignal = ImageVector.Builder(
            name = "TrafficSignal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 140f)
                horizontalLineTo(204f)
                verticalLineTo(84f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(204f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(60f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(52f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(164f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-36f, 72f)
                horizontalLineTo(76f)
                verticalLineTo(44f)
                horizontalLineTo(180f)
                close()
                moveToRelative(-52f, -92f)
                arcTo(32f, 32f, 0f, true, false, 96f, 88f)
                arcTo(32f, 32f, 0f, false, false, 128f, 120f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 80f)
                close()
                moveToRelative(0f, 120f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 200f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _TrafficSignal!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSignal: ImageVector? = null
