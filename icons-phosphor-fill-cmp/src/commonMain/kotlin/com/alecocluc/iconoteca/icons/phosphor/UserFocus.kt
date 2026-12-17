package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserFocus: ImageVector
    get() {
        if (_UserFocus != null) {
            return _UserFocus!!
        }
        _UserFocus = ImageVector.Builder(
            name = "UserFocus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(180f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(28f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveToRelative(-8f, 124f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(28f)
                horizontalLineTo(180f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(28f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(180f)
                arcTo(8f, 8f, 0f, false, false, 216f, 172f)
                close()
                moveTo(76f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(180f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(40f, 84f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                horizontalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(76f)
                arcTo(8f, 8f, 0f, false, false, 40f, 84f)
                close()
                moveToRelative(61f, 57.51f)
                arcTo(67.94f, 67.94f, 0f, false, false, 73.6f, 163.19f)
                arcTo(8f, 8f, 0f, false, false, 80f, 176f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 6.4f, -12.81f)
                arcTo(67.94f, 67.94f, 0f, false, false, 155f, 141.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                close()
            }
        }.build()
        return _UserFocus!!
    }

@Suppress("ObjectPropertyName")
private var _UserFocus: ImageVector? = null
