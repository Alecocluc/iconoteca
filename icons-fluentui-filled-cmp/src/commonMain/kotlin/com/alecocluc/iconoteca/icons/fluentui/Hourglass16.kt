package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hourglass16: ImageVector
    get() {
        if (_Hourglass16 != null) {
            return _Hourglass16!!
        }
        _Hourglass16 = ImageVector.Builder(
            name = "Hourglass16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.34f, 4.11f)
                curveToRelative(-0.13f, -0.24f, -0.26f, -0.6f, -0.31f, -1.11f)
                horizontalLineToRelative(5.94f)
                curveToRelative(-0.05f, 0.52f, -0.18f, 0.87f, -0.3f, 1.11f)
                curveToRelative(-0.17f, 0.31f, -0.4f, 0.55f, -0.69f, 0.8f)
                lineToRelative(-0.32f, 0.28f)
                lineToRelative(-0.19f, 0.15f)
                curveToRelative(-0.18f, 0.15f, -0.4f, 0.33f, -0.61f, 0.56f)
                arcTo(3f, 3f, 0f, false, false, 8f, 8f)
                arcToRelative(3f, 3f, 0f, false, false, -0.86f, -2.1f)
                arcToRelative(6.29f, 6.29f, 0f, false, false, -0.8f, -0.71f)
                lineToRelative(-0.32f, -0.27f)
                curveToRelative(-0.3f, -0.26f, -0.52f, -0.5f, -0.68f, -0.8f)
                close()
                moveTo(10.97f, 13f)
                horizontalLineTo(5.03f)
                curveToRelative(0.05f, -0.52f, 0.17f, -0.87f, 0.3f, -1.11f)
                curveToRelative(0.17f, -0.31f, 0.4f, -0.55f, 0.69f, -0.8f)
                lineToRelative(0.32f, -0.28f)
                lineToRelative(0.19f, -0.15f)
                curveToRelative(0.18f, -0.15f, 0.4f, -0.34f, 0.61f, -0.56f)
                arcTo(3f, 3f, 0f, false, false, 8f, 8f)
                arcToRelative(3f, 3f, 0f, false, false, 0.86f, 2.1f)
                arcToRelative(6.28f, 6.28f, 0f, false, false, 0.8f, 0.71f)
                lineToRelative(0.32f, 0.27f)
                curveToRelative(0.3f, 0.26f, 0.52f, 0.5f, 0.68f, 0.8f)
                curveToRelative(0.13f, 0.25f, 0.26f, 0.6f, 0.31f, 1.12f)
                close()
            }
        }.build()
        return _Hourglass16!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass16: ImageVector? = null
