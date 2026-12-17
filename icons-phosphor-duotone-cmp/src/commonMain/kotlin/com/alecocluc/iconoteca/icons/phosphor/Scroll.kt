package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Scroll: ImageVector
    get() {
        if (_Scroll != null) {
            return _Scroll!!
        }
        _Scroll = ImageVector.Builder(
            name = "Scroll",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 192f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(88f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                curveToRelative(0f, -10f, -8f, -16f, -8f, -16f)
                horizontalLineTo(216f)
                reflectiveCurveTo(224f, 182f, 224f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(104f)
                arcTo(8f, 8f, 0f, false, true, 96f, 104f)
                close()
                moveToRelative(8f, 40f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(128f, 48f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                curveToRelative(0f, 5.74f, 4.83f, 9.62f, 4.88f, 9.66f)
                horizontalLineToRelative(0f)
                arcTo(8f, 8f, 0f, false, true, 24f, 88f)
                arcToRelative(7.89f, 7.89f, 0f, false, true, -4.79f, -1.61f)
                horizontalLineToRelative(0f)
                curveTo(18.05f, 85.54f, 8f, 77.61f, 8f, 64f)
                arcTo(32f, 32f, 0f, false, true, 40f, 32f)
                horizontalLineTo(176f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                verticalLineTo(168f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 4.8f, 1.6f)
                curveTo(222f, 170.46f, 232f, 178.39f, 232f, 192f)
                close()
                moveTo(96.26f, 173.48f)
                arcTo(8.07f, 8.07f, 0f, false, true, 104f, 168f)
                horizontalLineToRelative(88f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(67.69f)
                arcTo(31.71f, 31.71f, 0f, false, true, 72f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 32f, 0f)
                curveToRelative(0f, -5.74f, -4.83f, -9.62f, -4.88f, -9.66f)
                arcTo(7.82f, 7.82f, 0f, false, true, 96.26f, 173.48f)
                close()
                moveTo(216f, 192f)
                arcToRelative(12.58f, 12.58f, 0f, false, false, -3.23f, -8f)
                horizontalLineToRelative(-94f)
                arcToRelative(26.92f, 26.92f, 0f, false, true, 1.21f, 8f)
                arcToRelative(31.82f, 31.82f, 0f, false, true, -4.29f, 16f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, false, 216f, 192f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
