package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle116: ImageVector
    get() {
        if (_NumberCircle116 != null) {
            return _NumberCircle116!!
        }
        _NumberCircle116 = ImageVector.Builder(
            name = "NumberCircle116",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(7.55f, -3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.5f)
                verticalLineToRelative(5.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.99f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -1.04f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.42f, -0.92f)
                arcToRelative(2.72f, 2.72f, 0f, false, false, 1.42f, -1.5f)
                arcToRelative(2.18f, 2.18f, 0f, false, false, 0.06f, -0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, -0.37f)
                close()
            }
        }.build()
        return _NumberCircle116!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle116: ImageVector? = null
