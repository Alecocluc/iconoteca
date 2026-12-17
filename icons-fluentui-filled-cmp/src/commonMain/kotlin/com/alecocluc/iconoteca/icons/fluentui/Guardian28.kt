package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guardian28: ImageVector
    get() {
        if (_Guardian28 != null) {
            return _Guardian28!!
        }
        _Guardian28 = ImageVector.Builder(
            name = "Guardian28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.66f, 10.48f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 3.67f, -5.96f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.67f, 5.96f)
                close()
                moveTo(23f, 19.53f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3f, -2.13f)
                verticalLineToRelative(-2.67f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineToRelative(-5.82f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, 0.07f, 0.77f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.44f, -0.81f, 2.69f, -2f, 3.32f)
                verticalLineToRelative(3.7f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.75f, 1.67f)
                arcTo(2.25f, 2.25f, 0f, false, false, 23f, 23.76f)
                verticalLineToRelative(-4.23f)
                close()
                moveToRelative(-7f, -2.62f)
                verticalLineToRelative(-4.16f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, -0.1f, -0.77f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.24f, 10f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 12.75f)
                verticalLineToRelative(4f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3f, 2.12f)
                verticalLineToRelative(4.75f)
                arcToRelative(2.37f, 2.37f, 0f, false, false, 4f, 1.74f)
                arcToRelative(2.37f, 2.37f, 0f, false, false, 4f, -1.73f)
                verticalLineToRelative(-4.76f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3f, -1.96f)
                close()
                moveTo(7.05f, 8.5f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 3.88f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -3.88f, 0f)
                close()
            }
        }.build()
        return _Guardian28!!
    }

@Suppress("ObjectPropertyName")
private var _Guardian28: ImageVector? = null
