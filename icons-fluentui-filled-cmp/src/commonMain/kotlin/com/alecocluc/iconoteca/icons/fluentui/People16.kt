package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People16: ImageVector
    get() {
        if (_People16 != null) {
            return _People16!!
        }
        _People16 = ImageVector.Builder(
            name = "People16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.97f, -0.6f, 1.73f, -1.41f, 2.23f)
                curveToRelative(-0.82f, 0.5f, -1.91f, 0.77f, -3.09f, 0.77f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 12.73f, 0.5f, 11.97f, 0.5f, 11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(6.65f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.35f, 1.5f)
                curveToRelative(0f, 0.77f, -0.47f, 1.4f, -1.1f, 1.83f)
                curveToRelative(-0.64f, 0.42f, -1.49f, 0.67f, -2.4f, 0.67f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -1.92f, -0.4f)
                curveToRelative(0.26f, -0.47f, 0.42f, -1f, 0.42f, -1.6f)
                curveToRelative(0f, -0.76f, -0.29f, -1.45f, -0.75f, -1.98f)
                lineTo(10f, 9f)
                horizontalLineToRelative(4.15f)
                close()
                moveTo(5f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(7f, 1f)
                arcTo(2.25f, 2.25f, 0f, true, true, 12f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
            }
        }.build()
        return _People16!!
    }

@Suppress("ObjectPropertyName")
private var _People16: ImageVector? = null
