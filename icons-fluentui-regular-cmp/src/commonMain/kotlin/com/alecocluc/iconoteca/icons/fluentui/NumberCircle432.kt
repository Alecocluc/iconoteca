package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle432: ImageVector
    get() {
        if (_NumberCircle432 != null) {
            return _NumberCircle432!!
        }
        _NumberCircle432 = ImageVector.Builder(
            name = "NumberCircle432",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(3f, 7.82f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -2.57f, -0.78f)
                lineToRelative(-5.95f, 8.94f)
                arcTo(1.3f, 1.3f, 0f, false, false, 11.56f, 20f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9.82f)
                close()
                moveToRelative(-2f, 1.98f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4.13f)
                lineTo(17f, 11.8f)
                close()
            }
        }.build()
        return _NumberCircle432!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle432: ImageVector? = null
