package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bed: ImageVector
    get() {
        if (_Bed != null) {
            return _Bed!!
        }
        _Bed = ImageVector.Builder(
            name = "Bed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 112f)
                verticalLineToRelative(56f)
                horizontalLineTo(104f)
                verticalLineTo(80f)
                horizontalLineTo(208f)
                arcTo(32f, 32f, 0f, false, true, 240f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 72f)
                horizontalLineTo(24f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 8f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(232f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcTo(40f, 40f, 0f, false, false, 208f, 72f)
                close()
                moveTo(24f, 88f)
                horizontalLineTo(96f)
                verticalLineToRelative(72f)
                horizontalLineTo(24f)
                close()
                moveToRelative(88f, 72f)
                verticalLineTo(88f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
