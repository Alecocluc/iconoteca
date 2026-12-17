package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbol20: ImageVector
    get() {
        if (_NumberSymbol20 != null) {
            return _NumberSymbol20!!
        }
        _NumberSymbol20 = ImageVector.Builder(
            name = "NumberSymbol20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.99f, 2.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.26f)
                lineTo(6.84f, 6.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-0.68f, 4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.89f)
                lineTo(5f, 17.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.26f)
                lineToRelative(0.67f, -3.88f)
                horizontalLineToRelative(4.48f)
                lineTo(11f, 17.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.26f)
                lineToRelative(0.67f, -3.88f)
                horizontalLineToRelative(3.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.84f)
                lineToRelative(0.69f, -4f)
                horizontalLineToRelative(3.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-2.88f)
                lineToRelative(0.62f, -3.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.26f)
                lineToRelative(-0.67f, 3.88f)
                horizontalLineTo(8.37f)
                lineToRelative(0.62f, -3.62f)
                close()
                moveTo(8.1f, 8f)
                horizontalLineToRelative(4.47f)
                lineToRelative(-0.68f, 4f)
                horizontalLineTo(7.42f)
                lineToRelative(0.69f, -4f)
                close()
            }
        }.build()
        return _NumberSymbol20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol20: ImageVector? = null
