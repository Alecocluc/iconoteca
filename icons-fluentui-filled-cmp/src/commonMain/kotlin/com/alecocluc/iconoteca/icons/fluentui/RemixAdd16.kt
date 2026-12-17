package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RemixAdd16: ImageVector
    get() {
        if (_RemixAdd16 != null) {
            return _RemixAdd16!!
        }
        _RemixAdd16 = ImageVector.Builder(
            name = "RemixAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.36f, 11.5f)
                horizontalLineToRelative(-2.2f)
                arcTo(5.5f, 5.5f, 0f, false, false, 8f, 2.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 2.64f, 3.5f)
                horizontalLineToRelative(2.2f)
                arcTo(5.5f, 5.5f, 0f, false, false, 8f, 13.5f)
                horizontalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0.75f, -9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _RemixAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd16: ImageVector? = null
