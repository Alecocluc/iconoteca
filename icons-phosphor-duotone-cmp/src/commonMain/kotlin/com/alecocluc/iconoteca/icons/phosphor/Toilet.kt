package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(167.92f, 222.87f)
                arcTo(8f, 8f, 0f, false, true, 160f, 232f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -7.92f, -9.13f)
                lineToRelative(4.34f, -30.36f)
                horizontalLineToRelative(0f)
                arcToRelative(88.21f, 88.21f, 0f, false, false, 71.14f, 0f)
                horizontalLineToRelative(0f)
                close()
                moveTo(184f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(72f)
                horizontalLineTo(192f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 184f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 120f, 64f)
                close()
                moveToRelative(52.32f, 133.14f)
                lineToRelative(3.52f, 24.6f)
                arcTo(16f, 16f, 0f, false, true, 160f, 240f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, true, -15.84f, -18.26f)
                lineToRelative(3.52f, -24.6f)
                arcTo(96.09f, 96.09f, 0f, false, true, 32f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 72f, 24f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcTo(96.09f, 96.09f, 0f, false, true, 172.32f, 197.14f)
                close()
                moveTo(72f, 104f)
                horizontalLineTo(184f)
                verticalLineTo(40f)
                horizontalLineTo(72f)
                close()
                moveToRelative(85.07f, 99.5f)
                arcToRelative(96.15f, 96.15f, 0f, false, true, -58.14f, 0f)
                lineTo(96f, 224f)
                horizontalLineToRelative(64f)
                close()
                moveTo(207.6f, 120f)
                horizontalLineTo(48.4f)
                arcToRelative(80f, 80f, 0f, false, false, 159.2f, 0f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
