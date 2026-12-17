package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flag28: ImageVector
    get() {
        if (_Flag28 != null) {
            return _Flag28!!
        }
        _Flag28 = ImageVector.Builder(
            name = "Flag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 16.5f)
                verticalLineToRelative(-12f)
                horizontalLineToRelative(16.4f)
                lineToRelative(-3.53f, 5.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.8f)
                lineToRelative(3.52f, 5.6f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(17.75f)
                curveToRelative(0.59f, 0f, 0.95f, -0.65f, 0.63f, -1.15f)
                lineToRelative(-4f, -6.35f)
                lineToRelative(4f, -6.35f)
                arcTo(0.75f, 0.75f, 0f, false, false, 23.25f, 3f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _Flag28!!
    }

@Suppress("ObjectPropertyName")
private var _Flag28: ImageVector? = null
