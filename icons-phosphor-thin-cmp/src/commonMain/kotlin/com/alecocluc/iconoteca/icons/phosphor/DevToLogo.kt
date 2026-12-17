package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DevToLogo: ImageVector
    get() {
        if (_DevToLogo != null) {
            return _DevToLogo!!
        }
        _DevToLogo = ImageVector.Builder(
            name = "DevToLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 60f)
                horizontalLineTo(24f)
                arcTo(12f, 12f, 0f, false, false, 12f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 232f, 60f)
                close()
                moveToRelative(4f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(124f, 100f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(124f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(87.85f, -2.92f)
                lineToRelative(-18f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -7.7f, 0f)
                lineToRelative(-18f, -64f)
                arcToRelative(4f, 4f, 0f, true, true, 7.7f, -2.16f)
                lineTo(190f, 145.23f)
                lineToRelative(14.15f, -50.31f)
                arcToRelative(4f, 4f, 0f, false, true, 7.7f, 2.16f)
                close()
                moveTo(64f, 92f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(8f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(120f)
                arcTo(28f, 28f, 0f, false, false, 64f, 92f)
                close()
                moveToRelative(20f, 44f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(60f)
                verticalLineTo(100f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
            }
        }.build()
        return _DevToLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DevToLogo: ImageVector? = null
