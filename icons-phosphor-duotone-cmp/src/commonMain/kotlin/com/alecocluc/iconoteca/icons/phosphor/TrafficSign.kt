package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrafficSign: ImageVector
    get() {
        if (_TrafficSign != null) {
            return _TrafficSign!!
        }
        _TrafficSign = ImageVector.Builder(
            name = "TrafficSign",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(237.49f, 134.05f)
                lineTo(134.05f, 237.49f)
                arcToRelative(8.54f, 8.54f, 0f, false, true, -12.1f, 0f)
                lineTo(18.51f, 134.05f)
                arcToRelative(8.54f, 8.54f, 0f, false, true, 0f, -12.1f)
                lineTo(122f, 18.51f)
                arcToRelative(8.54f, 8.54f, 0f, false, true, 12.1f, 0f)
                lineTo(237.49f, 122f)
                arcTo(8.54f, 8.54f, 0f, false, true, 237.49f, 134.05f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.15f, 116.29f)
                lineTo(139.71f, 12.85f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, -23.42f, 0f)
                lineTo(12.85f, 116.29f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 0f, 23.42f)
                lineTo(116.29f, 243.15f)
                horizontalLineToRelative(0f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 23.42f, 0f)
                lineTo(243.15f, 139.71f)
                arcToRelative(16.56f, 16.56f, 0f, false, false, 0f, -23.42f)
                close()
                moveToRelative(-11.31f, 12.1f)
                lineTo(128.39f, 231.84f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, -0.78f, 0f)
                horizontalLineToRelative(0f)
                lineTo(24.16f, 128.39f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 0f, -0.78f)
                lineTo(127.61f, 24.16f)
                arcTo(0.52f, 0.52f, 0f, false, true, 128f, 24f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, 0.4f, 0.16f)
                lineTo(231.84f, 127.61f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 0f, 0.78f)
                close()
                moveToRelative(-58.18f, -14f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(148.69f, 128f)
                horizontalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(36.69f)
                lineToRelative(-10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _TrafficSign!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSign: ImageVector? = null
