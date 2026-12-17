package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Home16: ImageVector
    get() {
        if (_Home16 != null) {
            return _Home16!!
        }
        _Home16 = ImageVector.Builder(
            name = "Home16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.69f, 1.26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.38f, 0f)
                lineTo(2.47f, 5.84f)
                curveToRelative(-0.3f, 0.28f, -0.47f, 0.68f, -0.47f, 1.1f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.93f)
                curveToRelative(0f, -0.41f, -0.17f, -0.8f, -0.47f, -1.09f)
                lineTo(8.7f, 1.26f)
                close()
            }
        }.build()
        return _Home16!!
    }

@Suppress("ObjectPropertyName")
private var _Home16: ImageVector? = null
