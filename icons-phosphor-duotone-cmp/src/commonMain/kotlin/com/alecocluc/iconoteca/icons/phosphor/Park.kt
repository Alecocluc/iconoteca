package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 160f)
                horizontalLineTo(160f)
                lineTo(192f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 192f)
                horizontalLineTo(200f)
                verticalLineTo(168f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 7.76f, -9.94f)
                lineToRelative(-32f, -128f)
                arcToRelative(8f, 8f, 0f, false, false, -15.52f, 0f)
                lineToRelative(-32f, 128f)
                arcTo(8f, 8f, 0f, false, false, 160f, 168f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(120f)
                verticalLineTo(176f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(144f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(16f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(192f, 65f)
                lineToRelative(21.75f, 87f)
                horizontalLineToRelative(-43.5f)
                close()
                moveTo(64f, 144f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(16f)
                horizontalLineTo(64f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(16f)
                horizontalLineTo(64f)
                close()
                moveToRelative(52f, -80f)
                arcTo(28f, 28f, 0f, true, false, 88f, 68f)
                arcTo(28f, 28f, 0f, false, false, 116f, 96f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 116f, 56f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
