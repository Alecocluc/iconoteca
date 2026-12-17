package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Image28: ImageVector
    get() {
        if (_Image28 != null) {
            return _Image28!!
        }
        _Image28 = ImageVector.Builder(
            name = "Image28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.77f, -0.23f, 1.49f, -0.63f, 2.08f)
                lineToRelative(-8.97f, -8.76f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 0f)
                lineToRelative(-8.97f, 8.76f)
                curveToRelative(-0.4f, -0.6f, -0.63f, -1.3f, -0.63f, -2.08f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(1.7f, 17.64f)
                curveToRelative(0.59f, 0.39f, 1.3f, 0.61f, 2.05f, 0.61f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.76f, 0f, 1.46f, -0.22f, 2.05f, -0.61f)
                lineToRelative(-8.95f, -8.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(4.7f, 24.39f)
                close()
                moveTo(20.75f, 10f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                close()
            }
        }.build()
        return _Image28!!
    }

@Suppress("ObjectPropertyName")
private var _Image28: ImageVector? = null
