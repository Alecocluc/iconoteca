package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowLeft16: ImageVector
    get() {
        if (_ArrowLeft16 != null) {
            return _ArrowLeft16!!
        }
        _ArrowLeft16 = ImageVector.Builder(
            name = "ArrowLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(4.46f)
                lineToRelative(3.29f, 2.94f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1f, 1.12f)
                lineTo(2f, 8.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.12f)
                lineTo(6.75f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1f, 1.12f)
                lineTo(4.46f, 7.25f)
                horizontalLineToRelative(8.79f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft16: ImageVector? = null
