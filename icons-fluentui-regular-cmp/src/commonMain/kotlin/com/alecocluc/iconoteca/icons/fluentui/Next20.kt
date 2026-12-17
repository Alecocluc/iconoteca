package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Next20: ImageVector
    get() {
        if (_Next20 != null) {
            return _Next20!!
        }
        _Next20 = ImageVector.Builder(
            name = "Next20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveTo(3f, 4.25f)
                curveToRelative(0f, -1f, 1.12f, -1.6f, 1.95f, -1.04f)
                lineToRelative(8.5f, 5.71f)
                curveToRelative(0.73f, 0.5f, 0.73f, 1.57f, 0f, 2.07f)
                lineToRelative(-8.5f, 5.8f)
                arcTo(1.25f, 1.25f, 0f, false, true, 3f, 15.75f)
                verticalLineTo(4.25f)
                close()
                moveToRelative(1.39f, -0.2f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.39f, 0.2f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.2f, 0.23f, 0.32f, 0.4f, 0.2f)
                lineToRelative(8.49f, -5.78f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, -0.42f)
                lineToRelative(-8.5f, -5.7f)
                close()
            }
        }.build()
        return _Next20!!
    }

@Suppress("ObjectPropertyName")
private var _Next20: ImageVector? = null
