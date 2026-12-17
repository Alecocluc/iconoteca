package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.EarphoneBluetooth: ImageVector
    get() {
        if (_EarphoneBluetooth != null) {
            return _EarphoneBluetooth!!
        }
        _EarphoneBluetooth = ImageVector.Builder(
            name = "EarphoneBluetooth",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6.57f, 12.77f)
                arcToRelative(6.9f, 6.9f, 0f, false, true, -0.57f, -2.77f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 16f)
                lineToRelative(-1f, 1f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10.83f, 19.83f)
                lineToRelative(6.36f, -6.37f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-4.19f, -4.24f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-6.42f, 6.36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
            }
        }.build()
        return _EarphoneBluetooth!!
    }

@Suppress("ObjectPropertyName")
private var _EarphoneBluetooth: ImageVector? = null
