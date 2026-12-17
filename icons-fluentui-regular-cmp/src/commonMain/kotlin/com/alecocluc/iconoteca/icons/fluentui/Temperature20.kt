package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Temperature20: ImageVector
    get() {
        if (_Temperature20 != null) {
            return _Temperature20!!
        }
        _Temperature20 = ImageVector.Builder(
            name = "Temperature20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5.06f)
                arcToRelative(2f, 2f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6.35f)
                arcTo(3.99f, 3.99f, 0f, false, false, 10f, 18f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -6.65f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6.75f)
                lineToRelative(0.14f, 0.15f)
                arcToRelative(3f, 3f, 0f, true, true, -4.29f, 0f)
                lineToRelative(0.15f, -0.15f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _Temperature20!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature20: ImageVector? = null
