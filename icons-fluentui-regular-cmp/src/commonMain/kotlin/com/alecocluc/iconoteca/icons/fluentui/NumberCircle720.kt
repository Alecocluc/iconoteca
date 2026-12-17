package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle720: ImageVector
    get() {
        if (_NumberCircle720 != null) {
            return _NumberCircle720!!
        }
        _NumberCircle720 = ImageVector.Builder(
            name = "NumberCircle720",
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
                moveTo(7.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.08f)
                arcTo(20.3f, 20.3f, 0f, false, false, 9f, 13.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.16f)
                arcToRelative(19.3f, 19.3f, 0f, false, true, 2.9f, -7.25f)
                verticalLineTo(6.8f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.8f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _NumberCircle720!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle720: ImageVector? = null
