package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SunHorizon: ImageVector
    get() {
        if (_SunHorizon != null) {
            return _SunHorizon!!
        }
        _SunHorizon = ImageVector.Builder(
            name = "SunHorizon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 144f)
                arcToRelative(64.33f, 64.33f, 0f, false, true, -2f, 16f)
                horizontalLineTo(66f)
                arcToRelative(64f, 64f, 0f, true, true, 126f, -16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 152f)
                horizontalLineTo(199.55f)
                arcToRelative(73.54f, 73.54f, 0f, false, false, 0.45f, -8f)
                arcToRelative(72f, 72f, 0f, false, false, -144f, 0f)
                arcToRelative(73.54f, 73.54f, 0f, false, false, 0.45f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(72f, 144f)
                arcToRelative(56f, 56f, 0f, true, true, 111.41f, 8f)
                horizontalLineTo(72.59f)
                arcTo(56.13f, 56.13f, 0f, false, true, 72f, 144f)
                close()
                moveToRelative(144f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 200f)
                close()
                moveTo(72.84f, 43.58f)
                arcToRelative(8f, 8f, 0f, false, true, 14.32f, -7.16f)
                lineToRelative(8f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -14.32f, 7.16f)
                close()
                moveToRelative(-56f, 48.84f)
                arcToRelative(8f, 8f, 0f, false, true, 10.74f, -3.57f)
                lineToRelative(16f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 14.31f)
                lineToRelative(-16f, -8f)
                arcTo(8f, 8f, 0f, false, true, 16.84f, 92.42f)
                close()
                moveToRelative(192f, 15.16f)
                arcToRelative(8f, 8f, 0f, false, true, 3.58f, -10.73f)
                lineToRelative(16f, -8f)
                arcToRelative(8f, 8f, 0f, true, true, 7.16f, 14.31f)
                lineToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -10.74f, -3.58f)
                close()
                moveToRelative(-48f, -55.16f)
                lineToRelative(8f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 14.32f, 7.16f)
                lineToRelative(-8f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -14.32f, -7.16f)
                close()
            }
        }.build()
        return _SunHorizon!!
    }

@Suppress("ObjectPropertyName")
private var _SunHorizon: ImageVector? = null
