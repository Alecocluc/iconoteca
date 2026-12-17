package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowEnterUp24: ImageVector
    get() {
        if (_ArrowEnterUp24 != null) {
            return _ArrowEnterUp24!!
        }
        _ArrowEnterUp24 = ImageVector.Builder(
            name = "ArrowEnterUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 21.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 9f, 18.25f)
                verticalLineTo(4.6f)
                lineTo(5.28f, 8.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.08f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.72f, -3.72f)
                verticalLineToRelative(13.66f)
                curveToRelative(0f, 1.2f, 0.93f, 2.17f, 2.1f, 2.25f)
                horizontalLineToRelative(6.65f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowEnterUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterUp24: ImageVector? = null
