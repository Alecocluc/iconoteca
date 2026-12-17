package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DevToLogo: ImageVector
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
                moveTo(232f, 52f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, false, 4f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(232f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 232f, 52f)
                close()
                moveToRelative(-4f, 128f)
                horizontalLineTo(28f)
                verticalLineTo(76f)
                horizontalLineTo(228f)
                close()
                moveTo(108f, 156f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(120f)
                arcTo(12f, 12f, 0f, false, true, 108f, 156f)
                close()
                moveToRelative(52.46f, -52.7f)
                arcToRelative(12f, 12f, 0f, true, true, 23.08f, -6.6f)
                lineTo(188f, 112.32f)
                lineToRelative(4.46f, -15.62f)
                arcToRelative(12f, 12f, 0f, false, true, 23.08f, 6.6f)
                lineToRelative(-16f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -23.08f, 0f)
                close()
                moveTo(56f, 168f)
                horizontalLineToRelative(8f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineToRelative(-8f)
                arcTo(36f, 36f, 0f, false, false, 64f, 88f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56f)
                arcTo(12f, 12f, 0f, false, false, 56f, 168f)
                close()
                moveToRelative(12f, -55.31f)
                arcTo(12f, 12f, 0f, false, true, 76f, 124f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -8f, 11.31f)
                close()
            }
        }.build()
        return _DevToLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DevToLogo: ImageVector? = null
