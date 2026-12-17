package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bookmark28: ImageVector
    get() {
        if (_Bookmark28 != null) {
            return _Bookmark28!!
        }
        _Bookmark28 = ImageVector.Builder(
            name = "Bookmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.75f)
                curveTo(6f, 4.95f, 7.46f, 3.5f, 9.25f, 3.5f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, 0.6f)
                lineTo(14f, 20.19f)
                lineToRelative(-6.8f, 5.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.6f)
                verticalLineToRelative(-18f)
                close()
                moveTo(9.25f, 5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(16.49f)
                lineToRelative(6.05f, -4.59f)
                curveToRelative(0.26f, -0.2f, 0.64f, -0.2f, 0.9f, 0f)
                lineToRelative(6.05f, 4.59f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _Bookmark28!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark28: ImageVector? = null
