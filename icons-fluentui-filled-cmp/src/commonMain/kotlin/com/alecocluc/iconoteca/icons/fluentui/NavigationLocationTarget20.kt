package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationLocationTarget20: ImageVector
    get() {
        if (_NavigationLocationTarget20 != null) {
            return _NavigationLocationTarget20!!
        }
        _NavigationLocationTarget20 = ImageVector.Builder(
            name = "NavigationLocationTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(2f, 10.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(11.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.07f, 0.27f)
                arcToRelative(4.47f, 4.47f, 0f, false, false, -1.85f, 1.23f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2.75f, 15f)
                horizontalLineToRelative(7.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.18f, 0.98f)
                curveToRelative(0.06f, 0.18f, 0.13f, 0.35f, 0.22f, 0.52f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(13.3f, 0.33f)
                arcToRelative(1f, 1f, 0f, true, true, -1.1f, -1.66f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 1.66f)
                close()
                moveToRelative(2.9f, -1.33f)
                horizontalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 16f, 17.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 12.05f, 15f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 15f, 11.05f)
                verticalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 18.95f, 14f)
                close()
                moveToRelative(-3.2f, 2.99f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.5f, -4.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.5f, 4.98f)
                close()
            }
        }.build()
        return _NavigationLocationTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationLocationTarget20: ImageVector? = null
