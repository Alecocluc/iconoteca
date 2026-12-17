package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown16: ImageVector
    get() {
        if (_ArrowDown16 != null) {
            return _ArrowDown16!!
        }
        _ArrowDown16 = ImageVector.Builder(
            name = "ArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.79f)
                lineToRelative(2.94f, -3.29f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, 1f)
                lineTo(8.56f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 0f)
                lineTo(3.2f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, -1f)
                lineToRelative(2.94f, 3.29f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown16: ImageVector? = null
