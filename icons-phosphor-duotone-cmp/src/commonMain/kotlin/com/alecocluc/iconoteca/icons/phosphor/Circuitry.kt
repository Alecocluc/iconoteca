package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Circuitry: ImageVector
    get() {
        if (_Circuitry != null) {
            return _Circuitry!!
        }
        _Circuitry = ImageVector.Builder(
            name = "Circuitry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveTo(88f, 184f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 184f)
                close()
                moveToRelative(80f, -64f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(88f, 160f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 88f, 160f)
                close()
                moveTo(48f, 48f)
                horizontalLineTo(80f)
                verticalLineToRelative(97.38f)
                arcToRelative(24f, 24f, 0f, true, false, 16f, 0f)
                verticalLineTo(115.31f)
                lineToRelative(48f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(48f)
                close()
                moveTo(208f, 208f)
                horizontalLineTo(160f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineTo(96f, 92.69f)
                verticalLineTo(48f)
                horizontalLineToRelative(32f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 2.34f, 5.66f)
                lineToRelative(16f, 16f)
                arcTo(23.74f, 23.74f, 0f, false, false, 144f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, -24f)
                arcToRelative(23.74f, 23.74f, 0f, false, false, -10.34f, 2.35f)
                lineTo(144f, 68.69f)
                verticalLineTo(48f)
                horizontalLineToRelative(64f)
                verticalLineTo(208f)
                close()
                moveTo(168f, 96f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 168f, 96f)
                close()
            }
        }.build()
        return _Circuitry!!
    }

@Suppress("ObjectPropertyName")
private var _Circuitry: ImageVector? = null
