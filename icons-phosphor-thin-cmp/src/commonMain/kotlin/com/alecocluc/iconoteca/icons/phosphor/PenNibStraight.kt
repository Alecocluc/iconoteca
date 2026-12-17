package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PenNibStraight: ImageVector
    get() {
        if (_PenNibStraight != null) {
            return _PenNibStraight!!
        }
        _PenNibStraight = ImageVector.Builder(
            name = "PenNibStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.75f, 125.66f)
                arcToRelative(1.14f, 1.14f, 0f, false, false, -0.1f, -0.19f)
                lineTo(188f, 70.94f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 68f, 32f)
                verticalLineTo(71f)
                lineTo(37.34f, 125.47f)
                lineToRelative(-0.1f, 0.19f)
                arcToRelative(12f, 12f, 0f, false, false, 1.15f, 12.5f)
                lineToRelative(86.44f, 112.28f)
                arcToRelative(4f, 4f, 0f, false, false, 6.34f, 0f)
                lineToRelative(86.49f, -112.35f)
                arcTo(12f, 12f, 0f, false, false, 218.75f, 125.66f)
                close()
                moveTo(80f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(68f)
                horizontalLineTo(76f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 80f, 28f)
                close()
                moveToRelative(48f, 120f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 148f)
                close()
                moveToRelative(83.27f, -14.72f)
                lineTo(132f, 236.25f)
                verticalLineTo(155.66f)
                arcToRelative(24f, 24f, 0f, true, false, -8f, 0f)
                verticalLineToRelative(80.58f)
                lineTo(44.78f, 133.34f)
                arcToRelative(4f, 4f, 0f, false, true, -0.4f, -4.06f)
                lineTo(74.35f, 76f)
                horizontalLineTo(181.66f)
                lineToRelative(30f, 53.28f)
                arcTo(4f, 4f, 0f, false, true, 211.27f, 133.28f)
                close()
            }
        }.build()
        return _PenNibStraight!!
    }

@Suppress("ObjectPropertyName")
private var _PenNibStraight: ImageVector? = null
