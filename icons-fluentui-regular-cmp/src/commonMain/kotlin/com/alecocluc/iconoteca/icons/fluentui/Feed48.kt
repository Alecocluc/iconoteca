package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed48: ImageVector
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
                moveTo(8.25f, 8.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(25.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(16f)
                curveToRelative(-0.16f, -0.43f, -0.25f, -0.9f, -0.25f, -1.38f)
                verticalLineTo(10.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-16f)
                close()
                moveTo(29.63f, 42f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-25.5f)
                curveTo(4f, 7.9f, 5.9f, 6f, 8.25f, 6f)
                horizontalLineToRelative(16f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineTo(14f)
                horizontalLineTo(40f)
                curveToRelative(2.22f, 0.08f, 4f, 1.91f, 4f, 4.15f)
                verticalLineToRelative(11.6f)
                curveTo(44f, 32.1f, 42.1f, 34f, 39.75f, 34f)
                horizontalLineToRelative(-5.02f)
                lineToRelative(-1.06f, 4.94f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -4.05f, 3.05f)
                close()
                moveToRelative(-1.13f, -3.88f)
                arcToRelative(1.38f, 1.38f, 0f, false, false, 2.73f, 0.3f)
                lineToRelative(4.55f, -21.14f)
                curveToRelative(0.06f, -0.27f, 0.15f, -0.53f, 0.25f, -0.78f)
                horizontalLineTo(28.5f)
                verticalLineToRelative(21.62f)
                close()
                moveToRelative(9.73f, -20.31f)
                lineTo(35.27f, 31.5f)
                horizontalLineToRelative(4.48f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-11.6f)
                arcToRelative(1.65f, 1.65f, 0f, false, false, -3.27f, -0.34f)
                close()
                moveTo(11.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(10f, 23.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(11.25f, 30f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _Feed48!!
    }

@Suppress("ObjectPropertyName")
private var _Feed48: ImageVector? = null
