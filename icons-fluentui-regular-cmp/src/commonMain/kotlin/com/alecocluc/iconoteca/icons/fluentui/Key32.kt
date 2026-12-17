package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Key32: ImageVector
    get() {
        if (_Key32 != null) {
            return _Key32!!
        }
        _Key32 = ImageVector.Builder(
            name = "Key32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 24f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                arcToRelative(8f, 8f, 0f, true, false, -7.68f, -5.74f)
                lineTo(4.6f, 22f)
                arcTo(2f, 2f, 0f, false, false, 4f, 23.41f)
                verticalLineTo(26f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(-1f, -12f)
                arcToRelative(6f, 6f, 0f, true, true, 6f, 6f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2.59f)
                lineToRelative(8.18f, -8.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.22f, -1.07f)
                curveToRelative(-0.26f, -0.67f, -0.4f, -1.4f, -0.4f, -2.17f)
                close()
            }
        }.build()
        return _Key32!!
    }

@Suppress("ObjectPropertyName")
private var _Key32: ImageVector? = null
