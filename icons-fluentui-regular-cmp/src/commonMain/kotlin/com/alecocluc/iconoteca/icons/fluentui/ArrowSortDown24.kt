package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSortDown24: ImageVector
    get() {
        if (_ArrowSortDown24 != null) {
            return _ArrowSortDown24!!
        }
        _ArrowSortDown24 = ImageVector.Builder(
            name = "ArrowSortDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.65f, 4f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(12.7f)
                lineToRelative(3.22f, -3.23f)
                curveToRelative(0.27f, -0.26f, 0.68f, -0.29f, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.69f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 0.07f)
                lineToRelative(-0.09f, -0.07f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.14f)
                lineToRelative(0.08f, 0.07f)
                lineTo(11f, 17.44f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ArrowSortDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortDown24: ImageVector? = null
