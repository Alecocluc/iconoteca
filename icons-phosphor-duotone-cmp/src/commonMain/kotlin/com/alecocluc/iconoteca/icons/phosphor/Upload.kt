package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(32f)
                verticalLineToRelative(64f)
                horizontalLineTo(224f)
                verticalLineTo(136f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(16f, 16f, 0f, false, true, 240f, 136f)
                close()
                moveTo(85.66f, 77.66f)
                lineTo(120f, 43.31f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(43.31f)
                lineToRelative(34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 85.66f, 77.66f)
                close()
                moveTo(200f, 168f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 200f, 168f)
                close()
            }
        }.build()
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
