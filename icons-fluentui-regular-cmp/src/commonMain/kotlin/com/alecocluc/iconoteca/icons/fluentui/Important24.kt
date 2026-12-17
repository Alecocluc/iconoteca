package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Important24: ImageVector
    get() {
        if (_Important24 != null) {
            return _Important24!!
        }
        _Important24 = ImageVector.Builder(
            name = "Important24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -3.88f, 3.88f)
                curveToRelative(0f, 2.92f, 1.21f, 6.55f, 1.82f, 8.2f)
                arcTo(2.19f, 2.19f, 0f, false, false, 12f, 15.5f)
                curveToRelative(0.9f, 0f, 1.74f, -0.54f, 2.06f, -1.42f)
                curveToRelative(0.61f, -1.64f, 1.82f, -5.25f, 1.82f, -8.2f)
                arcTo(3.88f, 3.88f, 0f, false, false, 12f, 2f)
                close()
                moveTo(9.62f, 5.88f)
                arcToRelative(2.38f, 2.38f, 0f, false, true, 4.76f, 0f)
                curveToRelative(0f, 2.65f, -1.12f, 6.04f, -1.72f, 7.68f)
                arcTo(0.69f, 0.69f, 0f, false, true, 12f, 14f)
                arcToRelative(0.69f, 0.69f, 0f, false, true, -0.65f, -0.44f)
                curveToRelative(-0.61f, -1.65f, -1.72f, -5.06f, -1.72f, -7.68f)
                close()
                moveTo(12f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-1f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Important24!!
    }

@Suppress("ObjectPropertyName")
private var _Important24: ImageVector? = null
