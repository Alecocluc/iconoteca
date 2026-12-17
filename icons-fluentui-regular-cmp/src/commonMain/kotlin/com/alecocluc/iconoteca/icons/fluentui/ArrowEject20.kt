package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowEject20: ImageVector
    get() {
        if (_ArrowEject20 != null) {
            return _ArrowEject20!!
        }
        _ArrowEject20 = ImageVector.Builder(
            name = "ArrowEject20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.6f, 5.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, 0f)
                lineToRelative(4.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.8f)
                lineToRelative(4.5f, -6f)
                close()
                moveToRelative(1.6f, -0.6f)
                curveToRelative(-0.6f, -0.8f, -1.8f, -0.8f, -2.4f, 0f)
                lineToRelative(-4.5f, 6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 13f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.2f, -2.4f)
                lineToRelative(-4.5f, -6f)
                close()
                moveTo(4f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _ArrowEject20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEject20: ImageVector? = null
