package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EjectSimple: ImageVector
    get() {
        if (_EjectSimple != null) {
            return _EjectSimple!!
        }
        _EjectSimple = ImageVector.Builder(
            name = "EjectSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.92f, 160f)
                horizontalLineTo(40.08f)
                arcToRelative(8.1f, 8.1f, 0f, false, true, -6.26f, -13.2f)
                lineTo(115.48f, 46f)
                arcToRelative(16.1f, 16.1f, 0f, false, true, 25f, 0f)
                lineTo(222.18f, 146.8f)
                arcTo(8.1f, 8.1f, 0f, false, true, 215.92f, 160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
                moveTo(25.59f, 158.84f)
                arcToRelative(16f, 16f, 0f, false, true, 2f, -17.07f)
                lineTo(109.26f, 40.94f)
                arcToRelative(24.11f, 24.11f, 0f, false, true, 37.48f, 0f)
                lineToRelative(81.65f, 100.83f)
                arcTo(16.1f, 16.1f, 0f, false, true, 215.91f, 168f)
                horizontalLineTo(40.09f)
                arcTo(16f, 16f, 0f, false, true, 25.59f, 158.84f)
                close()
                moveTo(40f, 151.91f)
                reflectiveCurveToRelative(0f, 0.09f, 0.08f, 0.11f)
                lineToRelative(175.83f, 0f)
                reflectiveCurveToRelative(0.08f, -0.09f, 0.08f, -0.13f)
                lineTo(134.3f, 51f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, -12.6f, 0f)
                lineTo(40f, 151.84f)
                arcTo(0.28f, 0.28f, 0f, false, false, 40f, 151.91f)
                close()
            }
        }.build()
        return _EjectSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EjectSimple: ImageVector? = null
