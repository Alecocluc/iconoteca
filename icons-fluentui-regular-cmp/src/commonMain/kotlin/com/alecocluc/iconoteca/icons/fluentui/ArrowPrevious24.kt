package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowPrevious24: ImageVector
    get() {
        if (_ArrowPrevious24 != null) {
            return _ArrowPrevious24!!
        }
        _ArrowPrevious24 = ImageVector.Builder(
            name = "ArrowPrevious24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5.75f, 3f)
                close()
                moveToRelative(13.03f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-8.25f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                lineToRelative(8.25f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineTo(11.06f, 12f)
                lineToRelative(7.72f, -7.72f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _ArrowPrevious24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious24: ImageVector? = null
