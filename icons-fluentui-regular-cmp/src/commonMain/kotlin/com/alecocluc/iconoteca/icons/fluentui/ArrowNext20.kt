package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowNext20: ImageVector
    get() {
        if (_ArrowNext20 != null) {
            return _ArrowNext20!!
        }
        _ArrowNext20 = ImageVector.Builder(
            name = "ArrowNext20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(9.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-7.85f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineTo(9.79f, 10f)
                lineTo(5.65f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _ArrowNext20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowNext20: ImageVector? = null
