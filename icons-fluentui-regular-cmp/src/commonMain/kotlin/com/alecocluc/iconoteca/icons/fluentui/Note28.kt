package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Note28: ImageVector
    get() {
        if (_Note28 != null) {
            return _Note28!!
        }
        _Note28 = ImageVector.Builder(
            name = "Note28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1f, 0f, 1.96f, -0.4f, 2.66f, -1.1f)
                lineToRelative(6f, -6f)
                curveToRelative(0.7f, -0.7f, 1.09f, -1.65f, 1.09f, -2.64f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                close()
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-4.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15f, 18.75f)
                verticalLineToRelative(4.75f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(12f, 16.38f)
                verticalLineToRelative(-4.38f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(4.38f)
                curveToRelative(-0.09f, 0.12f, -0.18f, 0.24f, -0.29f, 0.35f)
                lineToRelative(-6f, 6f)
                curveToRelative(-0.1f, 0.1f, -0.22f, 0.2f, -0.34f, 0.28f)
                close()
            }
        }.build()
        return _Note28!!
    }

@Suppress("ObjectPropertyName")
private var _Note28: ImageVector? = null
