package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DevToLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 56f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, false, 8f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(232f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 232f, 56f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(24f)
                verticalLineTo(72f)
                horizontalLineTo(232f)
                verticalLineTo(184f)
                close()
                moveTo(128f, 104f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(87.7f, -5.83f)
                lineToRelative(-18f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -15.4f, 0f)
                lineToRelative(-18f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 15.4f, -4.34f)
                lineTo(190f, 130.45f)
                lineToRelative(10.3f, -36.62f)
                arcToRelative(8f, 8f, 0f, true, true, 15.4f, 4.34f)
                close()
                moveTo(64f, 88f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(120f)
                arcTo(32f, 32f, 0f, false, false, 64f, 88f)
                close()
                moveToRelative(16f, 48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                verticalLineTo(104f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
            }
        }.build()
        return _DevToLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DevToLogo: ImageVector? = null
