package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Organization48: ImageVector
    get() {
        if (_Organization48 != null) {
            return _Organization48!!
        }
        _Organization48 = ImageVector.Builder(
            name = "Organization48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -1.25f, 14.9f)
                verticalLineTo(23f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(2.35f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-2.35f)
                curveToRelative(0f, -0.7f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.35f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-2.35f)
                arcTo(3.75f, 3.75f, 0f, false, false, 32.75f, 23f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-4.1f)
                arcTo(7.5f, 7.5f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(-5f, 7.5f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveToRelative(-11.25f, 25f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveToRelative(27.5f, -5f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _Organization48!!
    }

@Suppress("ObjectPropertyName")
private var _Organization48: ImageVector? = null
