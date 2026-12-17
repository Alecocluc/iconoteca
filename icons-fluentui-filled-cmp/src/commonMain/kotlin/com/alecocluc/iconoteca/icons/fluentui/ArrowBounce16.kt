package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBounce16: ImageVector
    get() {
        if (_ArrowBounce16 != null) {
            return _ArrowBounce16!!
        }
        _ArrowBounce16 = ImageVector.Builder(
            name = "ArrowBounce16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.25f, 4f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(6.56f)
                lineToRelative(5.72f, 5.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.97f, 4.97f)
                lineTo(3.56f, 5.5f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.4f, 0f, 0.74f, -0.34f, 0.74f, -0.75f)
                close()
            }
        }.build()
        return _ArrowBounce16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce16: ImageVector? = null
