package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Funnel: ImageVector
    get() {
        if (_Funnel != null) {
            return _Funnel!!
        }
        _Funnel = ImageVector.Builder(
            name = "Funnel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(221.9f, 61.38f)
                lineToRelative(-67.74f, 72.31f)
                arcToRelative(8f, 8f, 0f, false, false, -2.16f, 5.47f)
                verticalLineToRelative(55.49f)
                arcToRelative(8f, 8f, 0f, false, true, -3.56f, 6.66f)
                lineToRelative(-32f, 21.33f)
                arcTo(8f, 8f, 0f, false, true, 104f, 216f)
                verticalLineTo(139.16f)
                arcToRelative(8f, 8f, 0f, false, false, -2.16f, -5.47f)
                lineTo(34.1f, 61.38f)
                arcTo(8f, 8f, 0f, false, true, 40f, 48f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 221.9f, 61.38f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.6f, 49.53f)
                arcTo(15.81f, 15.81f, 0f, false, false, 216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 28.19f, 66.76f)
                lineToRelative(0.08f, 0.09f)
                lineTo(96f, 139.17f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 24.87f, 13.32f)
                lineToRelative(32f, -21.34f)
                arcTo(16f, 16f, 0f, false, false, 160f, 194.66f)
                verticalLineTo(139.17f)
                lineToRelative(67.74f, -72.32f)
                lineToRelative(0.08f, -0.09f)
                arcTo(15.8f, 15.8f, 0f, false, false, 230.6f, 49.53f)
                close()
                moveTo(40f, 56f)
                horizontalLineToRelative(0f)
                close()
                moveToRelative(108.34f, 72.28f)
                arcTo(15.92f, 15.92f, 0f, false, false, 144f, 139.17f)
                verticalLineToRelative(55.49f)
                lineTo(112f, 216f)
                verticalLineTo(139.17f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, -4.32f, -10.94f)
                lineTo(40f, 56f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Funnel!!
    }

@Suppress("ObjectPropertyName")
private var _Funnel: ImageVector? = null
