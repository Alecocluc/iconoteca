package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box28: ImageVector
    get() {
        if (_Box28 != null) {
            return _Box28!!
        }
        _Box28 = ImageVector.Builder(
            name = "Box28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 2.5f)
                curveToRelative(-0.9f, -0.36f, -1.9f, -0.36f, -2.8f, 0f)
                lineTo(3.74f, 6.05f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 8.6f)
                verticalLineToRelative(10.8f)
                curveToRelative(0f, 1.12f, 0.69f, 2.13f, 1.73f, 2.55f)
                lineToRelative(8.88f, 3.55f)
                curveToRelative(0.9f, 0.36f, 1.9f, 0.36f, 2.79f, 0f)
                lineToRelative(8.87f, -3.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 19.4f)
                verticalLineTo(8.6f)
                curveToRelative(0f, -1.12f, -0.68f, -2.13f, -1.73f, -2.55f)
                lineTo(15.4f, 2.5f)
                close()
                moveToRelative(-2.23f, 1.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.67f, 0f)
                lineToRelative(8.4f, 3.35f)
                lineToRelative(-3.61f, 1.44f)
                lineTo(10.4f, 5f)
                lineToRelative(2.77f, -1.1f)
                close()
                moveToRelative(-4.8f, 1.9f)
                lineToRelative(9.24f, 3.7f)
                lineToRelative(-3.6f, 1.44f)
                lineToRelative(-9.24f, -3.69f)
                lineToRelative(3.6f, -1.44f)
                close()
                moveTo(3.54f, 8.38f)
                lineToRelative(9.72f, 3.89f)
                verticalLineToRelative(11.88f)
                arcToRelative(2.27f, 2.27f, 0f, false, true, -0.08f, -0.03f)
                lineToRelative(-8.88f, -3.55f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.79f, -1.16f)
                verticalLineTo(8.6f)
                curveToRelative(0f, -0.08f, 0.01f, -0.16f, 0.03f, -0.23f)
                close()
                moveToRelative(11.22f, 15.77f)
                verticalLineTo(12.26f)
                lineToRelative(9.73f, -3.9f)
                lineToRelative(0.02f, 0.24f)
                verticalLineToRelative(10.8f)
                curveToRelative(0f, 0.5f, -0.31f, 0.97f, -0.79f, 1.16f)
                lineToRelative(-8.87f, 3.55f)
                lineToRelative(-0.09f, 0.03f)
                close()
            }
        }.build()
        return _Box28!!
    }

@Suppress("ObjectPropertyName")
private var _Box28: ImageVector? = null
