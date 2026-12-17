package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People12: ImageVector
    get() {
        if (_People12 != null) {
            return _People12!!
        }
        _People12 = ImageVector.Builder(
            name = "People12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.15f, 7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.5f, 8.5f)
                curveToRelative(0f, 0.77f, -0.47f, 1.4f, -1.1f, 1.83f)
                curveToRelative(-0.64f, 0.42f, -1.49f, 0.67f, -2.4f, 0.67f)
                curveToRelative(-0.91f, 0f, -1.76f, -0.25f, -2.4f, -0.67f)
                curveTo(0.97f, 9.91f, 0.5f, 9.27f, 0.5f, 8.5f)
                curveTo(0.5f, 7.67f, 1.17f, 7f, 2f, 7f)
                horizontalLineToRelative(4.15f)
                close()
                moveTo(10f, 7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0.7f, -0.43f, 1.21f, -0.98f, 1.53f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, -2.02f, 0.47f)
                curveToRelative(-0.25f, 0f, -0.5f, -0.02f, -0.74f, -0.06f)
                curveToRelative(0.43f, -0.5f, 0.74f, -1.16f, 0.74f, -1.94f)
                curveToRelative(0f, -0.56f, -0.19f, -1.08f, -0.5f, -1.5f)
                horizontalLineToRelative(2f)
                close()
                moveTo(4f, 1.5f)
                arcTo(2.25f, 2.25f, 0f, true, true, 4f, 6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(4.75f, 1f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
            }
        }.build()
        return _People12!!
    }

@Suppress("ObjectPropertyName")
private var _People12: ImageVector? = null
