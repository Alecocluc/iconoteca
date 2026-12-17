package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RemixAdd32: ImageVector
    get() {
        if (_RemixAdd32 != null) {
            return _RemixAdd32!!
        }
        _RemixAdd32 = ImageVector.Builder(
            name = "RemixAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(13f)
                arcToRelative(14f, 14f, 0f, false, true, 9.26f, 24.5f)
                horizontalLineToRelative(-3.45f)
                arcTo(12f, 12f, 0f, false, false, 16f, 4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(13.95f, 13.95f, 0f, false, false, 1.28f, 5.85f)
                arcTo(14f, 14f, 0f, false, false, 16f, 30f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, -5.81f, -22.5f)
                horizontalLineTo(6.74f)
                arcTo(13.97f, 13.97f, 0f, false, false, 2f, 16f)
                close()
                moveToRelative(14f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _RemixAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd32: ImageVector? = null
