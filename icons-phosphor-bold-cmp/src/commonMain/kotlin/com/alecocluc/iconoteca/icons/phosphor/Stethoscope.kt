package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stethoscope: ImageVector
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
                moveTo(240f, 152f)
                arcToRelative(40f, 40f, 0f, true, false, -52.64f, 37.94f)
                arcTo(28f, 28f, 0f, false, true, 160f, 212f)
                horizontalLineTo(136f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(146.9f)
                curveToRelative(31.73f, -5.78f, 56f, -34.09f, 56f, -67.73f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineTo(79.17f)
                curveToRelative(0f, 24.4f, -19.47f, 44.52f, -43.41f, 44.83f)
                arcTo(44f, 44f, 0f, false, true, 52f, 80f)
                verticalLineTo(44f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 40f)
                verticalLineTo(80f)
                arcToRelative(68f, 68f, 0f, false, false, 56f, 66.93f)
                verticalLineTo(184f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                horizontalLineToRelative(24f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 51.61f, -45.72f)
                arcTo(40.08f, 40.08f, 0f, false, false, 240f, 152f)
                close()
                moveToRelative(-40f, 16f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 168f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
