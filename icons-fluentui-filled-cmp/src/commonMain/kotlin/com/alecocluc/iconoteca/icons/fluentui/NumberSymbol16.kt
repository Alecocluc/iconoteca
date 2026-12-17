package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol16: ImageVector
    get() {
        if (_NumberSymbol16 != null) {
            return _NumberSymbol16!!
        }
        _NumberSymbol16 = ImageVector.Builder(
            name = "NumberSymbol16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, -0.2f)
                lineTo(10.18f, 5f)
                horizontalLineTo(6.7f)
                lineToRelative(0.3f, -2.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, -0.22f)
                lineTo(5.17f, 5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.2f)
                lineToRelative(-0.42f, 3f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(1.56f)
                lineToRelative(-0.3f, 2.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.22f)
                lineTo(5.83f, 11f)
                horizontalLineToRelative(3.49f)
                lineTo(9f, 13.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.22f)
                lineToRelative(0.34f, -2.36f)
                horizontalLineToRelative(1.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.2f)
                lineToRelative(0.42f, -3f)
                horizontalLineToRelative(1.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.56f)
                lineToRelative(0.3f, -2.15f)
                close()
                moveTo(9.95f, 6.5f)
                lineToRelative(-0.43f, 3f)
                horizontalLineTo(6.04f)
                lineToRelative(0.43f, -3f)
                horizontalLineToRelative(3.49f)
                close()
            }
        }.build()
        return _NumberSymbol16!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol16: ImageVector? = null
