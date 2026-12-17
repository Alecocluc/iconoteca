package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowPrevious12: ImageVector
    get() {
        if (_ArrowPrevious12 != null) {
            return _ArrowPrevious12!!
        }
        _ArrowPrevious12 = ImageVector.Builder(
            name = "ArrowPrevious12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.81f, 6f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(5.22f, 5.47f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(6.81f, 6f)
                close()
                moveTo(3f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _ArrowPrevious12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowPrevious12: ImageVector? = null
