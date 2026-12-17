package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Skull: ImageVector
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
                moveTo(116f, 132f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 116f, 132f)
                close()
                moveToRelative(48f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 108f)
                close()
                moveToRelative(72f, 8f)
                curveToRelative(0f, 29.85f, -13.05f, 57.78f, -36f, 77.52f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(193.52f)
                curveToRelative(-23f, -19.74f, -36f, -47.67f, -36f, -77.52f)
                curveTo(20f, 58.65f, 68.45f, 12f, 128f, 12f)
                reflectiveCurveTo(236f, 58.65f, 236f, 116f)
                close()
                moveToRelative(-24f, 0f)
                curveToRelative(0f, -44.11f, -37.68f, -80f, -84f, -80f)
                reflectiveCurveTo(44f, 71.89f, 44f, 116f)
                curveToRelative(0f, 24.31f, 11.41f, 47f, 31.31f, 62.3f)
                arcTo(12f, 12f, 0f, false, true, 80f, 187.82f)
                verticalLineTo(212f)
                horizontalLineTo(96f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(16f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(16f)
                verticalLineTo(187.82f)
                arcToRelative(12f, 12f, 0f, false, true, 4.69f, -9.51f)
                curveTo(200.59f, 163f, 212f, 140.31f, 212f, 116f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
