package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExit48: ImageVector
    get() {
        if (_ArrowExit48 != null) {
            return _ArrowExit48!!
        }
        _ArrowExit48 = ImageVector.Builder(
            name = "ArrowExit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 6f)
                arcTo(6.5f, 6.5f, 0f, false, false, 6f, 12.5f)
                verticalLineToRelative(23f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-18f)
                arcTo(3.5f, 3.5f, 0f, false, true, 9f, 35.5f)
                verticalLineToRelative(-23f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 9f)
                horizontalLineToRelative(18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-18f)
                close()
                moveToRelative(22.56f, 8.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineToRelative(5.94f, 5.94f)
                horizontalLineTo(17.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(21.38f)
                lineToRelative(-5.94f, 5.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(8.5f, -8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-8.5f, -8.5f)
                close()
            }
        }.build()
        return _ArrowExit48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExit48: ImageVector? = null
