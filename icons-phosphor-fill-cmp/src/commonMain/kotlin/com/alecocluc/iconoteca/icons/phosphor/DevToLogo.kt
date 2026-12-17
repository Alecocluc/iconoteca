package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DevToLogo: ImageVector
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
                moveTo(80f, 120f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                verticalLineTo(104f)
                arcTo(16f, 16f, 0f, false, true, 80f, 120f)
                close()
                moveTo(248f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, true, 8f, 184f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 24f, 56f)
                horizontalLineTo(232f)
                arcTo(16f, 16f, 0f, false, true, 248f, 72f)
                close()
                moveTo(96f, 120f)
                arcTo(32f, 32f, 0f, false, false, 64f, 88f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                close()
                moveToRelative(32f, 0f)
                verticalLineTo(104f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(128f)
                verticalLineTo(136f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(82.17f, -31.7f)
                arcToRelative(8f, 8f, 0f, false, false, -9.87f, 5.53f)
                lineTo(190f, 130.45f)
                lineTo(179.7f, 93.83f)
                arcToRelative(8f, 8f, 0f, false, false, -15.4f, 4.34f)
                lineToRelative(18f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 15.4f, 0f)
                lineToRelative(18f, -64f)
                arcTo(8f, 8f, 0f, false, false, 210.17f, 88.3f)
                close()
            }
        }.build()
        return _DevToLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DevToLogo: ImageVector? = null
