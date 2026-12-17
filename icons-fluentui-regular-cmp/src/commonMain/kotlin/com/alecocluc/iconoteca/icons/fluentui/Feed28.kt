package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed28: ImageVector
    get() {
        if (_Feed28 != null) {
            return _Feed28!!
        }
        _Feed28 = ImageVector.Builder(
            name = "Feed28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.78f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(6.03f, 14f)
                curveToRelative(0f, -0.42f, 0.34f, -0.76f, 0.75f, -0.76f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(17.1f, 25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 21.73f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 3f)
                horizontalLineToRelative(8.9f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.76f, 2.75f)
                verticalLineToRelative(2.24f)
                horizontalLineToRelative(7.04f)
                curveToRelative(1.31f, -0.06f, 2.68f, 0.84f, 2.68f, 2.52f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(20.5f)
                lineToRelative(-0.66f, 3.08f)
                curveToRelative(-0.32f, 1.48f, -1.34f, 1.95f, -2.75f, 1.95f)
                close()
                moveTo(4.75f, 4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 0.96f, 0.78f, 1.74f, 1.75f, 1.74f)
                horizontalLineToRelative(9.83f)
                arcToRelative(2.66f, 2.66f, 0f, false, true, -0.17f, -0.98f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(11.66f, 18.01f)
                curveToRelative(0f, 1.2f, 1.72f, 1.38f, 1.97f, 0.21f)
                lineToRelative(2.74f, -12.74f)
                curveToRelative(0.04f, -0.18f, 0.09f, -0.34f, 0.15f, -0.5f)
                horizontalLineToRelative(-4.86f)
                verticalLineToRelative(13.03f)
                close()
                moveToRelative(6.18f, -12.22f)
                lineToRelative(-1.76f, 8.17f)
                horizontalLineToRelative(2.55f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-6.7f)
                curveToRelative(0f, -0.63f, -0.49f, -1f, -0.99f, -1.02f)
                horizontalLineToRelative(-0.14f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -0.91f, 0.8f)
                close()
            }
        }.build()
        return _Feed28!!
    }

@Suppress("ObjectPropertyName")
private var _Feed28: ImageVector? = null
