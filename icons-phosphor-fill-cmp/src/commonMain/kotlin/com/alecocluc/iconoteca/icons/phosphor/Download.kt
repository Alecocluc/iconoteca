package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(74.34f, 85.66f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 74.34f)
                lineTo(120f, 108.69f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(84.69f)
                lineToRelative(34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveTo(240f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(84.4f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineTo(111f, 145f)
                arcTo(24f, 24f, 0f, false, false, 145f, 145f)
                lineToRelative(23.8f, -23.8f)
                arcTo(4f, 4f, 0f, false, true, 171.6f, 120f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 136f)
                close()
                moveToRelative(-40f, 32f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 200f, 168f)
                close()
            }
        }.build()
        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null
