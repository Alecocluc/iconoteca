package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Stethoscope: ImageVector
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
            ) {
                moveTo(232f, 152f)
                arcToRelative(32f, 32f, 0f, true, false, -39.93f, 31f)
                arcToRelative(8f, 8f, 0f, false, false, -0.07f, 1f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(136f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(143.48f)
                curveToRelative(31.47f, -4f, 56f, -31.47f, 56f, -64.31f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(79.17f)
                curveToRelative(0f, 26.58f, -21.25f, 48.49f, -47.36f, 48.83f)
                arcTo(48f, 48f, 0f, false, true, 48f, 80f)
                verticalLineTo(40f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 40f)
                verticalLineTo(80f)
                arcToRelative(64f, 64f, 0f, false, false, 56f, 63.49f)
                verticalLineTo(184f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                horizontalLineToRelative(24f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -0.07f, -1f)
                arcTo(32f, 32f, 0f, false, false, 232f, 152f)
                close()
                moveToRelative(-32f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 200f, 160f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
