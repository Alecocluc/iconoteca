package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Lamp: ImageVector
    get() {
        if (_Lamp != null) {
            return _Lamp!!
        }
        _Lamp = ImageVector.Builder(
            name = "Lamp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 152f)
                horizontalLineTo(16f)
                lineTo(64f, 40f)
                horizontalLineTo(192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.35f, 148.85f)
                lineToRelative(-48f, -112f)
                arcTo(8f, 8f, 0f, false, false, 192f, 32f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -7.35f, 4.85f)
                lineToRelative(-48f, 112f)
                arcTo(8f, 8f, 0f, false, false, 16f, 160f)
                horizontalLineTo(120f)
                verticalLineToRelative(48f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(160f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 7.35f, -11.15f)
                close()
                moveTo(28.13f, 144f)
                lineTo(69.28f, 48f)
                horizontalLineTo(186.72f)
                lineToRelative(41.15f, 96f)
                close()
            }
        }.build()
        return _Lamp!!
    }

@Suppress("ObjectPropertyName")
private var _Lamp: ImageVector? = null
