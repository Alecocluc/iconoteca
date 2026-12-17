package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Bank: ImageVector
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
            ) {
                moveTo(248f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 208f)
                close()
                moveTo(16.3f, 98.18f)
                arcToRelative(8f, 8f, 0f, false, true, 3.51f, -9f)
                lineToRelative(104f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 8.38f, 0f)
                lineToRelative(104f, 64f)
                arcTo(8f, 8f, 0f, false, true, 232f, 104f)
                horizontalLineTo(208f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(104f)
                horizontalLineTo(24f)
                arcTo(8f, 8f, 0f, false, true, 16.3f, 98.18f)
                close()
                moveTo(144f, 160f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
            }
        }.build()
        return _Bank!!
    }

@Suppress("ObjectPropertyName")
private var _Bank: ImageVector? = null
