package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flag24: ImageVector
    get() {
        if (_Flag24 != null) {
            return _Flag24!!
        }
        _Flag24 = ImageVector.Builder(
            name = "Flag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.75f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.62f, 0f, 0.98f, 0.7f, 0.6f, 1.2f)
                lineTo(16.7f, 9.75f)
                lineToRelative(4.16f, 5.55f)
                curveToRelative(0.38f, 0.5f, 0.02f, 1.2f, -0.6f, 1.2f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(15.75f, 0.75f)
                horizontalLineTo(4.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(14.25f)
                lineToRelative(-3.6f, -4.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.9f)
                lineToRelative(3.6f, -4.8f)
                close()
            }
        }.build()
        return _Flag24!!
    }

@Suppress("ObjectPropertyName")
private var _Flag24: ImageVector? = null
