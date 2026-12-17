package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol32: ImageVector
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
                moveTo(14.98f, 3.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, -0.4f)
                lineTo(11.58f, 10f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.18f)
                lineToRelative(-1.4f, 7f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5.38f)
                lineToRelative(-1.36f, 6.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.4f)
                lineToRelative(1.44f, -7.2f)
                horizontalLineToRelative(6.96f)
                lineToRelative(-1.36f, 6.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, 0.4f)
                lineToRelative(1.44f, -7.2f)
                horizontalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6.18f)
                lineToRelative(1.4f, -7f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.38f)
                lineToRelative(1.36f, -6.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.96f, -0.4f)
                lineTo(20.58f, 10f)
                horizontalLineToRelative(-6.96f)
                lineToRelative(1.36f, -6.8f)
                close()
                moveToRelative(3.8f, 15.8f)
                horizontalLineToRelative(-6.96f)
                lineToRelative(1.4f, -7f)
                horizontalLineToRelative(6.96f)
                lineToRelative(-1.4f, 7f)
                close()
            }
        }.build()
        return _NumberSymbol32!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol32: ImageVector? = null
