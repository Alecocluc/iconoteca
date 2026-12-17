package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guardian24: ImageVector
    get() {
        if (_Guardian24 != null) {
            return _Guardian24!!
        }
        _Guardian24 = ImageVector.Builder(
            name = "Guardian24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(6f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-3.1f, 0.75f)
                curveToRelative(0.06f, 0.24f, 0.1f, 0.49f, 0.1f, 0.75f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2.5f, 1.94f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -3.25f, 1.56f)
                arcTo(2f, 2f, 0f, false, true, 4.5f, 20f)
                verticalLineToRelative(-3.56f)
                arcTo(2f, 2f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(6f)
                curveToRelative(1.26f, 0f, 2.32f, 0.85f, 2.65f, 2f)
                close()
                moveToRelative(1.03f, 0f)
                horizontalLineToRelative(5.32f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(1.75f)
                arcToRelative(2f, 2f, 0f, false, true, -2.5f, 1.94f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -3.25f, 1.56f)
                arcTo(2f, 2f, 0f, false, true, 13.5f, 20f)
                verticalLineToRelative(-3.26f)
                arcToRelative(3f, 3f, 0f, false, false, 1f, -2.24f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.26f, -0.03f, -0.5f, -0.07f, -0.75f)
                close()
            }
        }.build()
        return _Guardian24!!
    }

@Suppress("ObjectPropertyName")
private var _Guardian24: ImageVector? = null
