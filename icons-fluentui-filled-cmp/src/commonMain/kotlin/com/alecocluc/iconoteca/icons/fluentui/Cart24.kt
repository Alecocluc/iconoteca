package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cart24: ImageVector
    get() {
        if (_Cart24 != null) {
            return _Cart24!!
        }
        _Cart24 = ImageVector.Builder(
            name = "Cart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(0.56f)
                curveToRelative(0.95f, 0f, 1.52f, 0.64f, 1.84f, 1.23f)
                curveToRelative(0.22f, 0.4f, 0.38f, 0.86f, 0.5f, 1.27f)
                horizontalLineToRelative(12.6f)
                curveToRelative(0.83f, 0f, 1.43f, 0.8f, 1.2f, 1.6f)
                lineTo(18.12f, 14f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.64f, 2f)
                horizontalLineTo(9.53f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.65f, -2.02f)
                lineToRelative(-0.76f, -2.78f)
                lineToRelative(-1.26f, -4.24f)
                verticalLineToRelative(-0.01f)
                curveToRelative(-0.16f, -0.57f, -0.3f, -1.1f, -0.52f, -1.5f)
                curveTo(4.13f, 5.07f, 3.96f, 5f, 3.8f, 5f)
                horizontalLineToRelative(-0.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(9f, 21f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Cart24!!
    }

@Suppress("ObjectPropertyName")
private var _Cart24: ImageVector? = null
