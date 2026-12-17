package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbol28: ImageVector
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
                moveTo(12.98f, 3.4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.46f, -0.3f)
                lineTo(10.28f, 9f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.22f)
                lineTo(8.6f, 17f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(5.54f)
                lineToRelative(-1.27f, 6.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.46f, 0.3f)
                lineToRelative(1.34f, -6.4f)
                horizontalLineToRelative(6.47f)
                lineToRelative(-1.27f, 6.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.46f, 0.3f)
                lineToRelative(1.34f, -6.4f)
                horizontalLineToRelative(6.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.11f)
                lineToRelative(1.36f, -6.5f)
                horizontalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.44f)
                lineToRelative(1.17f, -5.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.46f, -0.3f)
                lineTo(18.28f, 9f)
                horizontalLineToRelative(-6.47f)
                lineToRelative(1.17f, -5.6f)
                close()
                moveTo(16.61f, 17f)
                horizontalLineToRelative(-6.47f)
                lineToRelative(1.36f, -6.5f)
                horizontalLineToRelative(6.47f)
                lineTo(16.6f, 17f)
                close()
            }
        }.build()
        return _NumberSymbol28!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbol28: ImageVector? = null
