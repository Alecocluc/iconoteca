package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Radio: ImageVector
    get() {
        if (_Radio != null) {
            return _Radio!!
        }
        _Radio = ImageVector.Builder(
            name = "Radio",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 80f)
                horizontalLineTo(32f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 216f, 80f)
                close()
                moveToRelative(-56f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 176f)
                close()
                moveToRelative(-8f, -40f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(232f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 5.7f, -7.66f)
                lineToRelative(160f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 4.6f, 15.33f)
                lineTo(86.51f, 72f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 88f)
                close()
                moveTo(216f, 200f)
                verticalLineTo(88f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineTo(216f)
                close()
                moveToRelative(-16f, -56f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 200f, 144f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 184f, 144f)
                close()
            }
        }.build()
        return _Radio!!
    }

@Suppress("ObjectPropertyName")
private var _Radio: ImageVector? = null
