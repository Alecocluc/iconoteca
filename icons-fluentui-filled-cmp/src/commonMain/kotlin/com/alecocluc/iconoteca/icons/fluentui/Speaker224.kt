package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker224: ImageVector
    get() {
        if (_Speaker224 != null) {
            return _Speaker224!!
        }
        _Speaker224 = ImageVector.Builder(
            name = "Speaker224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.25f)
                verticalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.08f, 0.93f)
                lineToRelative(-4.5f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.49f, -0.18f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 16.5f, 2f, 15.49f, 2f, 14.25f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 8.5f, 3f, 7.5f, 4.25f, 7.5f)
                horizontalLineToRelative(3.68f)
                curveToRelative(0.18f, 0f, 0.36f, -0.07f, 0.5f, -0.19f)
                lineToRelative(4.49f, -4f)
                curveToRelative(0.8f, -0.71f, 2.08f, -0.14f, 2.08f, 0.94f)
                close()
                moveToRelative(4f, 1.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0.15f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, 0f, 11.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.9f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, 0f, -10.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.15f, -1.05f)
                close()
                moveToRelative(-1.86f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 0.3f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, 0f, 6.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.32f, -0.72f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 0f, -5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.3f, -1.02f)
                close()
            }
        }.build()
        return _Speaker224!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker224: ImageVector? = null
