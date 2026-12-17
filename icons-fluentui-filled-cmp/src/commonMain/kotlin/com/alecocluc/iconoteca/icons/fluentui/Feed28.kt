package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Feed28: ImageVector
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
                moveTo(5.25f, 25f)
                horizontalLineTo(17.1f)
                curveToRelative(1.41f, 0f, 2.43f, -0.48f, 2.75f, -1.96f)
                lineToRelative(0.66f, -3.08f)
                horizontalLineToRelative(2.86f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-6.7f)
                curveToRelative(0f, -1.68f, -1.36f, -2.58f, -2.67f, -2.52f)
                horizontalLineTo(16.4f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 13.66f, 3f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 5.75f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.79f, 1.46f, 3.24f, 3.25f, 3.24f)
                close()
                moveTo(16.41f, 9.48f)
                horizontalLineToRelative(4.86f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, -0.15f, 0.49f)
                lineToRelative(-2.74f, 12.74f)
                curveToRelative(-0.25f, 1.17f, -1.97f, 0.99f, -1.97f, -0.2f)
                verticalLineTo(9.48f)
                close()
                moveToRelative(-9.63f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(0f, 9.02f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -5.27f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _Feed28!!
    }

@Suppress("ObjectPropertyName")
private var _Feed28: ImageVector? = null
