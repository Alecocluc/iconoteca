package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bank: ImageVector
    get() {
        if (_Bank != null) {
            return _Bank!!
        }
        _Bank = ImageVector.Builder(
            name = "Bank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 96f)
                horizontalLineTo(24f)
                lineTo(128f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 104f)
                horizontalLineTo(48f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(208f)
                verticalLineTo(104f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 4.19f, -14.81f)
                lineToRelative(-104f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -8.38f, 0f)
                lineToRelative(-104f, 64f)
                arcTo(8f, 8f, 0f, false, false, 24f, 104f)
                close()
                moveToRelative(40f, 0f)
                horizontalLineTo(96f)
                verticalLineToRelative(64f)
                horizontalLineTo(64f)
                close()
                moveToRelative(80f, 0f)
                verticalLineToRelative(64f)
                horizontalLineTo(112f)
                verticalLineTo(104f)
                close()
                moveToRelative(48f, 64f)
                horizontalLineTo(160f)
                verticalLineTo(104f)
                horizontalLineToRelative(32f)
                close()
                moveTo(128f, 41.39f)
                lineTo(203.74f, 88f)
                horizontalLineTo(52.26f)
                close()
                moveTo(248f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 208f)
                close()
            }
        }.build()
        return _Bank!!
    }

@Suppress("ObjectPropertyName")
private var _Bank: ImageVector? = null
