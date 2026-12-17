package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Stamp: ImageVector
    get() {
        if (_Stamp != null) {
            return _Stamp!!
        }
        _Stamp = ImageVector.Builder(
            name = "Stamp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(159.46f, 53f)
                lineToRelative(-17.78f, 83f)
                horizontalLineTo(114.32f)
                lineTo(96.54f, 53f)
                arcTo(24f, 24f, 0f, false, true, 120f, 24f)
                horizontalLineToRelative(16f)
                arcTo(24f, 24f, 0f, false, true, 159.46f, 53f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 224f)
                close()
                moveToRelative(0f, -80f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(144f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(56.43f)
                lineTo(88.72f, 54.71f)
                arcTo(32f, 32f, 0f, false, true, 120f, 16f)
                horizontalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, 31.29f, 38.71f)
                lineTo(151.57f, 128f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 144f)
                close()
                moveTo(120.79f, 128f)
                horizontalLineToRelative(14.42f)
                lineToRelative(16.43f, -76.65f)
                arcTo(16f, 16f, 0f, false, false, 136f, 32f)
                horizontalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -15.65f, 19.35f)
                close()
                moveTo(208f, 184f)
                verticalLineTo(144f)
                horizontalLineTo(48f)
                verticalLineToRelative(40f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _Stamp!!
    }

@Suppress("ObjectPropertyName")
private var _Stamp: ImageVector? = null
