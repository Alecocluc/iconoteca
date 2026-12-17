package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol28: ImageVector
    get() {
        if (_NumberSymbol28 != null) {
            return _NumberSymbol28!!
        }
        _NumberSymbol28 = ImageVector.Builder(
            name = "NumberSymbol28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.98f, 3.2f)
                arcToRelative(1f, 1f, 0f, true, false, -1.96f, -0.4f)
                lineTo(9.75f, 9f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5.34f)
                lineToRelative(-1.22f, 6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.7f)
                lineToRelative(-1.18f, 5.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.96f, 0.4f)
                lineTo(9.75f, 19f)
                horizontalLineToRelative(5.96f)
                lineToRelative(-1.19f, 5.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.96f, 0.4f)
                lineToRelative(1.27f, -6.2f)
                horizontalLineTo(23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4.84f)
                lineToRelative(1.22f, -6f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4.2f)
                lineToRelative(1.18f, -5.8f)
                arcToRelative(1f, 1f, 0f, true, false, -1.96f, -0.4f)
                lineTo(17.75f, 9f)
                horizontalLineTo(11.8f)
                lineToRelative(1.19f, -5.8f)
                close()
                moveTo(16.12f, 17f)
                horizontalLineToRelative(-5.96f)
                lineToRelative(1.22f, -6f)
                horizontalLineToRelative(5.96f)
                lineToRelative(-1.22f, 6f)
                close()
            }
        }.build()
        return _NumberSymbol28!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol28: ImageVector? = null
