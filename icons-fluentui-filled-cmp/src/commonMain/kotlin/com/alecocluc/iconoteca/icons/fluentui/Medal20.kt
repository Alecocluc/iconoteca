package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Medal20: ImageVector
    get() {
        if (_Medal20 != null) {
            return _Medal20!!
        }
        _Medal20 = ImageVector.Builder(
            name = "Medal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveTo(5.11f, 2.22f)
                arcToRelative(1.84f, 1.84f, 0f, false, false, 0.2f, 1.65f)
                lineToRelative(4.11f, 6.17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -2.91f, 1.62f)
                lineTo(3.42f, 7.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 5.64f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.45f, 0.12f, -0.9f, 0.36f, -1.28f)
                lineToRelative(0.63f, -1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.12f, -0.99f)
                close()
                moveToRelative(9.78f, 0f)
                curveToRelative(0.46f, 0.2f, 0.85f, 0.55f, 1.12f, 1f)
                lineToRelative(0.63f, 1.05f)
                curveToRelative(0.24f, 0.39f, 0.36f, 0.83f, 0.36f, 1.28f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.49f, -0.15f, 0.97f, -0.42f, 1.38f)
                lineToRelative(-3.09f, 4.63f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -2.91f, -1.62f)
                lineToRelative(4.11f, -6.17f)
                arcToRelative(1.84f, 1.84f, 0f, false, false, 0.2f, -1.65f)
                close()
                moveTo(13.16f, 2f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, 0.7f, 1.31f)
                lineTo(12.73f, 5f)
                horizontalLineTo(7.27f)
                lineTo(6.14f, 3.31f)
                arcTo(0.84f, 0.84f, 0f, false, true, 6.84f, 2f)
                horizontalLineToRelative(6.32f)
                close()
            }
        }.build()
        return _Medal20!!
    }

@Suppress("ObjectPropertyName")
private var _Medal20: ImageVector? = null
