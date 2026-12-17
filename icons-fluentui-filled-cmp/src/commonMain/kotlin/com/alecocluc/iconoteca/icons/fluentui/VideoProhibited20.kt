package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoProhibited20: ImageVector
    get() {
        if (_VideoProhibited20 != null) {
            return _VideoProhibited20!!
        }
        _VideoProhibited20 = ImageVector.Builder(
            name = "VideoProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2.1f, 7.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveTo(10f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.59f, 2.97f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 9.26f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-4.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.1f, -0.7f)
                close()
                moveToRelative(10.54f, -4.78f)
                curveToRelative(0.83f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                lineTo(14f, 13.37f)
                verticalLineTo(6.63f)
                lineToRelative(2.04f, -1.4f)
                close()
            }
        }.build()
        return _VideoProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited20: ImageVector? = null
