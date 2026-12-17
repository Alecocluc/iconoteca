package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBounce24: ImageVector
    get() {
        if (_ArrowBounce24 != null) {
            return _ArrowBounce24!!
        }
        _ArrowBounce24 = ImageVector.Builder(
            name = "ArrowBounce24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(8.56f)
                lineToRelative(8.72f, 8.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(8.5f, -8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-7.97f, 7.97f)
                lineTo(4.56f, 7.5f)
                horizontalLineToRelative(5.7f)
                curveToRelative(0.4f, 0f, 0.74f, -0.34f, 0.74f, -0.75f)
                close()
            }
        }.build()
        return _ArrowBounce24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce24: ImageVector? = null
