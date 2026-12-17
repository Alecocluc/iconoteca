package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Feed48: ImageVector
    get() {
        if (_Feed48 != null) {
            return _Feed48!!
        }
        _Feed48 = ImageVector.Builder(
            name = "Feed48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.63f, 42f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.82f, 0f, 3.4f, -1.27f, 3.79f, -3.06f)
                lineTo(34.73f, 34f)
                horizontalLineToRelative(5.02f)
                curveTo(42.1f, 34f, 44f, 32.1f, 44f, 29.75f)
                verticalLineToRelative(-11.6f)
                arcTo(4.16f, 4.16f, 0f, false, false, 40f, 14f)
                horizontalLineTo(28.5f)
                verticalLineToRelative(-3.75f)
                curveTo(28.5f, 7.9f, 26.6f, 6f, 24.25f, 6f)
                horizontalLineToRelative(-16f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(25.5f)
                curveTo(4f, 39.2f, 6.8f, 42f, 10.25f, 42f)
                horizontalLineToRelative(19.38f)
                close()
                moveTo(28.5f, 16.5f)
                horizontalLineToRelative(7.53f)
                curveToRelative(-0.1f, 0.25f, -0.19f, 0.5f, -0.25f, 0.78f)
                lineTo(31.23f, 38.4f)
                arcToRelative(1.38f, 1.38f, 0f, false, true, -2.73f, -0.29f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(-15.5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(11.25f, 22f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveTo(10f, 31.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _Feed48!!
    }

@Suppress("ObjectPropertyName")
private var _Feed48: ImageVector? = null
