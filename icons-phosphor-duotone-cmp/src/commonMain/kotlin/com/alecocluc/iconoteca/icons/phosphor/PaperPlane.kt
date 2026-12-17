package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(221.28f, 215.51f)
                lineToRelative(-90.71f, -31f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, -5.38f, 0f)
                lineToRelative(-90.47f, 31f)
                arcToRelative(8f, 8f, 0f, false, true, -9.67f, -11.44f)
                lineToRelative(95.85f, -168f)
                arcToRelative(8f, 8f, 0f, false, true, 14f, 0f)
                lineToRelative(96.09f, 168f)
                arcTo(8f, 8f, 0f, false, true, 221.28f, 215.51f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.9f, 200.09f)
                lineTo(141.85f, 32.18f)
                arcToRelative(16f, 16f, 0f, false, false, -27.89f, 0f)
                lineToRelative(-95.89f, 168f)
                arcToRelative(16f, 16f, 0f, false, false, 19.25f, 22.92f)
                lineToRelative(90.47f, -31f)
                lineToRelative(0.1f, 0f)
                lineToRelative(0.09f, 0f)
                lineToRelative(90.68f, 31f)
                arcToRelative(16f, 16f, 0f, false, false, 19.24f, -23f)
                close()
                moveToRelative(-14f, 7.84f)
                lineTo(136f, 177.86f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(57.78f)
                lineTo(32.12f, 207.94f)
                lineTo(32f, 208f)
                lineTo(127.86f, 40f)
                lineTo(224f, 208f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null
