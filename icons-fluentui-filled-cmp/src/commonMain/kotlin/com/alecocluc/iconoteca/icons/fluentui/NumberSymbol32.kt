package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol32: ImageVector
    get() {
        if (_NumberSymbol32 != null) {
            return _NumberSymbol32!!
        }
        _NumberSymbol32 = ImageVector.Builder(
            name = "NumberSymbol32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.97f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.44f, -0.5f)
                lineTo(11.2f, 9.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.44f)
                lineToRelative(-1.43f, 7f)
                horizontalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(4.5f)
                lineToRelative(-1.22f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.44f, 0.5f)
                lineToRelative(1.33f, -6.5f)
                horizontalLineToRelative(6.95f)
                lineToRelative(-1.22f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.45f, 0.5f)
                lineToRelative(1.32f, -6.5f)
                horizontalLineToRelative(5.95f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.44f)
                lineToRelative(1.43f, -7f)
                horizontalLineToRelative(5.01f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-4.5f)
                lineToRelative(1.23f, -6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.45f, -0.5f)
                lineTo(20.7f, 9.5f)
                horizontalLineToRelative(-6.95f)
                lineToRelative(1.22f, -6f)
                close()
                moveTo(18.77f, 19f)
                horizontalLineToRelative(-6.95f)
                lineToRelative(1.43f, -7f)
                horizontalLineToRelative(6.95f)
                lineToRelative(-1.43f, 7f)
                close()
            }
        }.build()
        return _NumberSymbol32!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol32: ImageVector? = null
