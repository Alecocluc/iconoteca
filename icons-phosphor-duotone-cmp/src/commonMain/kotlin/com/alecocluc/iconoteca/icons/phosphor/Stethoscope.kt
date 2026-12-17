package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Stethoscope: ImageVector
    get() {
        if (_Stethoscope != null) {
            return _Stethoscope!!
        }
        _Stethoscope = ImageVector.Builder(
            name = "Stethoscope",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 152f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 232f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 212f, 152f)
                close()
                moveToRelative(-4.55f, 39.29f)
                arcTo(48.08f, 48.08f, 0f, false, true, 160f, 232f)
                horizontalLineTo(136f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                verticalLineTo(143.49f)
                arcTo(64f, 64f, 0f, false, true, 32f, 80f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 48f, 24f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                arcToRelative(48f, 48f, 0f, false, false, 48.64f, 48f)
                curveToRelative(26.11f, -0.34f, 47.36f, -22.25f, 47.36f, -48.83f)
                verticalLineTo(40f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(79.17f)
                curveToRelative(0f, 32.84f, -24.53f, 60.29f, -56f, 64.31f)
                verticalLineTo(184f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(24f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, 31.22f, -25f)
                arcToRelative(40f, 40f, 0f, true, true, 16.23f, 0.27f)
                close()
                moveTo(224f, 152f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 224f, 152f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
