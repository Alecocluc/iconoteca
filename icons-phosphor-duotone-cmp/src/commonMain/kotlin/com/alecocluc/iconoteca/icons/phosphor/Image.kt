package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(178.06f)
                lineToRelative(-39.72f, -39.72f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 0f)
                lineTo(147.31f, 164f)
                lineTo(97.66f, 114.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(32f, 168.69f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(158.75f)
                lineToRelative(-26.07f, -26.06f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineToRelative(-20f, 20f)
                lineToRelative(-44f, -44f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineTo(40f, 149.37f)
                verticalLineTo(56f)
                close()
                moveTo(40f, 172f)
                lineToRelative(52f, -52f)
                lineToRelative(80f, 80f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 28f)
                horizontalLineTo(194.63f)
                lineToRelative(-36f, -36f)
                lineToRelative(20f, -20f)
                lineTo(216f, 181.38f)
                verticalLineTo(200f)
                close()
                moveTo(144f, 100f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 100f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
