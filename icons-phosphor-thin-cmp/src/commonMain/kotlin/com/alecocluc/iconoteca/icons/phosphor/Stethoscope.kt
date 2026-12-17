package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Stethoscope: ImageVector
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
                moveTo(208f, 152f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 208f, 152f)
                close()
                moveToRelative(-4.17f, 35.79f)
                arcTo(44.06f, 44.06f, 0f, false, true, 160f, 228f)
                horizontalLineTo(136f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(139.85f)
                arcTo(60f, 60f, 0f, false, true, 36f, 80f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 48f, 28f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(80f)
                arcToRelative(52f, 52f, 0f, false, false, 52.69f, 52f)
                curveTo(125f, 131.63f, 148f, 107.93f, 148f, 79.17f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(79.17f)
                curveToRelative(0f, 32f, -24.84f, 58.59f, -56f, 60.69f)
                verticalLineTo(184f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(24f)
                arcToRelative(36.05f, 36.05f, 0f, false, false, 35.8f, -32.25f)
                arcToRelative(36f, 36f, 0f, true, true, 8f, 0f)
                close()
                moveTo(228f, 152f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 228f, 152f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
