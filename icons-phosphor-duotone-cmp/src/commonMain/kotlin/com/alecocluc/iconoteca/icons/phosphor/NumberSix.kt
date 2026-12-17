package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSix: ImageVector
    get() {
        if (_NumberSix != null) {
            return _NumberSix!!
        }
        _NumberSix = ImageVector.Builder(
            name = "NumberSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 104f)
                arcToRelative(56f, 56f, 0f, false, false, -15.62f, 2.23f)
                lineTo(143f, 51.93f)
                arcTo(8f, 8f, 0f, true, false, 129f, 44.08f)
                lineToRelative(-49.55f, 88f)
                arcTo(56f, 56f, 0f, true, false, 128f, 104f)
                close()
                moveToRelative(0f, 96f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 128f, 200f)
                close()
            }
        }.build()
        return _NumberSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSix: ImageVector? = null
