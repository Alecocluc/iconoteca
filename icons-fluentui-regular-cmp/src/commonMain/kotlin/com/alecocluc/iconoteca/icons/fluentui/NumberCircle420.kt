package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle420: ImageVector
    get() {
        if (_NumberCircle420 != null) {
            return _NumberCircle420!!
        }
        _NumberCircle420 = ImageVector.Builder(
            name = "NumberCircle420",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(2f, 4.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.37f, -0.41f)
                lineToRelative(-3.54f, 5.17f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.5f, 0.94f)
                horizontalLineToRelative(3.4f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(6.3f)
                close()
                moveToRelative(-1f, 0.82f)
                verticalLineTo(11f)
                horizontalLineTo(8.35f)
                lineTo(11f, 7.12f)
                close()
            }
        }.build()
        return _NumberCircle420!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle420: ImageVector? = null
