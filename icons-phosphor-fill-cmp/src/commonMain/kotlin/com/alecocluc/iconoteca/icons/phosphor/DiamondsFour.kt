package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DiamondsFour: ImageVector
    get() {
        if (_DiamondsFour != null) {
            return _DiamondsFour!!
        }
        _DiamondsFour = ImageVector.Builder(
            name = "DiamondsFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(86.9f, 73.82f)
                arcToRelative(16.72f, 16.72f, 0f, false, true, 0f, -23.65f)
                lineToRelative(29.27f, -29.28f)
                arcToRelative(16.75f, 16.75f, 0f, false, true, 23.66f, 0f)
                lineTo(169.1f, 50.17f)
                arcToRelative(16.72f, 16.72f, 0f, false, true, 0f, 23.65f)
                lineTo(139.83f, 103.1f)
                arcToRelative(16.75f, 16.75f, 0f, false, true, -23.66f, 0f)
                horizontalLineToRelative(0f)
                close()
                moveToRelative(148.21f, 42.35f)
                lineTo(205.83f, 86.89f)
                arcToRelative(16.74f, 16.74f, 0f, false, false, -23.65f, 0f)
                lineTo(152.9f, 116.17f)
                arcToRelative(16.75f, 16.75f, 0f, false, false, 0f, 23.66f)
                lineToRelative(29.28f, 29.28f)
                horizontalLineToRelative(0f)
                arcToRelative(16.74f, 16.74f, 0f, false, false, 23.65f, 0f)
                lineToRelative(29.28f, -29.28f)
                arcTo(16.75f, 16.75f, 0f, false, false, 235.11f, 116.17f)
                close()
                moveToRelative(-132f, 0f)
                lineTo(73.82f, 86.89f)
                arcToRelative(16.74f, 16.74f, 0f, false, false, -23.65f, 0f)
                lineTo(20.89f, 116.17f)
                arcToRelative(16.75f, 16.75f, 0f, false, false, 0f, 23.66f)
                lineToRelative(29.28f, 29.28f)
                horizontalLineToRelative(0f)
                arcToRelative(16.74f, 16.74f, 0f, false, false, 23.65f, 0f)
                lineToRelative(29.28f, -29.28f)
                arcTo(16.75f, 16.75f, 0f, false, false, 103.1f, 116.17f)
                close()
                moveToRelative(36.73f, 36.73f)
                arcToRelative(16.75f, 16.75f, 0f, false, false, -23.66f, 0f)
                lineTo(86.9f, 182.18f)
                arcToRelative(16.72f, 16.72f, 0f, false, false, 0f, 23.65f)
                lineToRelative(29.27f, 29.28f)
                horizontalLineToRelative(0f)
                arcToRelative(16.75f, 16.75f, 0f, false, false, 23.66f, 0f)
                lineToRelative(29.27f, -29.28f)
                arcToRelative(16.72f, 16.72f, 0f, false, false, 0f, -23.65f)
                close()
            }
        }.build()
        return _DiamondsFour!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondsFour: ImageVector? = null
