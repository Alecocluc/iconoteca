package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonEdit24: ImageVector
    get() {
        if (_PersonEdit24 != null) {
            return _PersonEdit24!!
        }
        _PersonEdit24 = ImageVector.Builder(
            name = "PersonEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 17.86f)
                lineTo(16.35f, 14f)
                horizontalLineTo(6.26f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.4f, 1.94f, 3.57f, 3f, 6.49f, 3.2f)
                curveToRelative(0f, -0.18f, 0.02f, -0.37f, 0.06f, -0.56f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.71f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(7.1f, 10.67f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _PersonEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit24: ImageVector? = null
