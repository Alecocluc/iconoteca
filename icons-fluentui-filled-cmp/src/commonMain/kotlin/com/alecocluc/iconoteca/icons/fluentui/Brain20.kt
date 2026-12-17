package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain20: ImageVector
    get() {
        if (_Brain20 != null) {
            return _Brain20!!
        }
        _Brain20 = ImageVector.Builder(
            name = "Brain20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 17.25f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, 4.89f, -1.64f)
                lineToRelative(0.04f, -0.19f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.77f, -6.08f)
                curveToRelative(0.49f, -0.46f, 0.8f, -1.11f, 0.8f, -1.84f)
                verticalLineToRelative(-0.2f)
                curveToRelative(0f, -1.28f, -0.9f, -2.4f, -2.17f, -2.64f)
                lineToRelative(-0.4f, -0.08f)
                lineToRelative(-0.13f, -0.63f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -3.8f, -1.49f)
                verticalLineToRelative(14.8f)
                close()
                moveToRelative(-1f, -14.79f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -3.8f, 1.49f)
                lineToRelative(-0.12f, 0.63f)
                lineToRelative(-0.41f, 0.08f)
                arcTo(2.7f, 2.7f, 0f, false, false, 3f, 7.3f)
                verticalLineToRelative(0.2f)
                curveToRelative(0f, 0.73f, 0.31f, 1.38f, 0.8f, 1.84f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.78f, 6.08f)
                lineToRelative(0.03f, 0.19f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 4.89f, 1.64f)
                verticalLineTo(2.46f)
                close()
            }
        }.build()
        return _Brain20!!
    }

@Suppress("ObjectPropertyName")
private var _Brain20: ImageVector? = null
