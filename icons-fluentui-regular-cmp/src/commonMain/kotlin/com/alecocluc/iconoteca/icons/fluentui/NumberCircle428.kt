package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle428: ImageVector
    get() {
        if (_NumberCircle428 != null) {
            return _NumberCircle428!!
        }
        _NumberCircle428 = ImageVector.Builder(
            name = "NumberCircle428",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(2.5f, 6.42f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, -2.02f, -0.6f)
                lineToRelative(-5.4f, 8.2f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.8f, 1.48f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(17.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8.42f)
                close()
                moveTo(15f, 9.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-4.1f)
                lineTo(15f, 9.75f)
                close()
            }
        }.build()
        return _NumberCircle428!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle428: ImageVector? = null
