package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Skull: ImageVector
    get() {
        if (_Skull != null) {
            return _Skull!!
        }
        _Skull = ImageVector.Builder(
            name = "Skull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 104f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 92f, 104f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 144f)
                close()
                moveToRelative(72f, -40f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 164f, 104f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 144f)
                close()
                moveTo(128f, 16f)
                curveTo(70.65f, 16f, 24f, 60.86f, 24f, 116f)
                curveToRelative(0f, 34.1f, 18.27f, 66f, 48f, 84.28f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(200.28f)
                curveTo(213.73f, 182f, 232f, 150.1f, 232f, 116f)
                curveTo(232f, 60.86f, 185.35f, 16f, 128f, 16f)
                close()
                moveToRelative(44.12f, 172.69f)
                arcToRelative(8f, 8f, 0f, false, false, -4.12f, 7f)
                verticalLineTo(216f)
                horizontalLineTo(152f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(120f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(88f)
                verticalLineTo(195.69f)
                arcToRelative(8f, 8f, 0f, false, false, -4.12f, -7f)
                curveTo(56.81f, 173.69f, 40f, 145.84f, 40f, 116f)
                curveToRelative(0f, -46.32f, 39.48f, -84f, 88f, -84f)
                reflectiveCurveToRelative(88f, 37.68f, 88f, 84f)
                curveTo(216f, 145.83f, 199.19f, 173.69f, 172.12f, 188.69f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
