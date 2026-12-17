package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForward24: ImageVector
    get() {
        if (_ArrowForward24 != null) {
            return _ArrowForward24!!
        }
        _ArrowForward24 = ImageVector.Builder(
            name = "ArrowForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.72f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(5f, 5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.72f, -3.72f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6.25f, 6.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(7.75f, 7.75f, 0f, false, true, 10.75f, 10f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-3.72f, -3.72f)
                close()
            }
        }.build()
        return _ArrowForward24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward24: ImageVector? = null
