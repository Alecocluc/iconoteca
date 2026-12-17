package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Braces24: ImageVector
    get() {
        if (_Braces24 != null) {
            return _Braces24!!
        }
        _Braces24 = ImageVector.Builder(
            name = "Braces24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3.94f)
                arcTo(3f, 3f, 0f, false, true, 5.18f, 12f)
                arcTo(3f, 3f, 0f, false, true, 6f, 14.06f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-3.94f)
                arcToRelative(1f, 1f, 0f, false, false, -0.76f, -0.97f)
                lineToRelative(-0.48f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.94f)
                lineToRelative(0.48f, -0.12f)
                arcTo(1f, 1f, 0f, false, false, 4f, 9.94f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.94f)
                arcToRelative(3f, 3f, 0f, false, false, 0.82f, 2.06f)
                arcToRelative(3f, 3f, 0f, false, false, -0.82f, 2.06f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3.94f)
                arcToRelative(1f, 1f, 0f, false, true, 0.76f, -0.97f)
                lineToRelative(0.48f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.94f)
                lineToRelative(-0.48f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.76f, -0.97f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Braces24!!
    }

@Suppress("ObjectPropertyName")
private var _Braces24: ImageVector? = null
