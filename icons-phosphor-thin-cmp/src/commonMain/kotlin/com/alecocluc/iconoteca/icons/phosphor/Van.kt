package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Van: ImageVector
    get() {
        if (_Van != null) {
            return _Van!!
        }
        _Van = ImageVector.Builder(
            name = "Van",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 117.4f)
                lineTo(205.47f, 64.3f)
                arcToRelative(12f, 12f, 0f, false, false, -9.21f, -4.3f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(52.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineToRelative(56.58f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(120f)
                arcTo(4f, 4f, 0f, false, false, 251f, 117.4f)
                close()
                moveTo(199.36f, 69.47f)
                lineTo(239.3f, 116f)
                horizontalLineTo(172f)
                verticalLineTo(68f)
                horizontalLineToRelative(24.26f)
                arcTo(4f, 4f, 0f, false, true, 199.36f, 69.47f)
                close()
                moveTo(100f, 116f)
                verticalLineTo(68f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(48f)
                close()
                moveTo(32f, 68f)
                horizontalLineTo(92f)
                verticalLineToRelative(48f)
                horizontalLineTo(28f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 32f, 68f)
                close()
                moveTo(80f, 212f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 80f, 212f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 192f, 212f)
                close()
                moveToRelative(48f, -24f)
                horizontalLineTo(219.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(107.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(124f)
                horizontalLineTo(244f)
                verticalLineToRelative(60f)
                arcTo(4f, 4f, 0f, false, true, 240f, 188f)
                close()
            }
        }.build()
        return _Van!!
    }

@Suppress("ObjectPropertyName")
private var _Van: ImageVector? = null
