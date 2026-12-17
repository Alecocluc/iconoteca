package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Merge16: ImageVector
    get() {
        if (_Merge16 != null) {
            return _Merge16!!
        }
        _Merge16 = ImageVector.Builder(
            name = "Merge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.79f)
                curveToRelative(0.83f, 0f, 1.62f, 0.38f, 2.15f, 1.03f)
                lineToRelative(1.5f, 1.88f)
                curveToRelative(0.42f, 0.53f, 1.07f, 0.84f, 1.75f, 0.84f)
                horizontalLineToRelative(1.79f)
                lineToRelative(-1.57f, -2.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.18f, -0.92f)
                lineToRelative(2.5f, 3.25f)
                curveToRelative(0.21f, 0.27f, 0.21f, 0.65f, 0f, 0.92f)
                lineToRelative(-2.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.18f, -0.92f)
                lineToRelative(1.57f, -2.04f)
                horizontalLineTo(9.7f)
                curveToRelative(-0.38f, 0f, -0.74f, 0.17f, -0.97f, 0.47f)
                lineToRelative(-1.5f, 1.87f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4.3f, 12.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.56f)
                curveToRelative(0.68f, 0f, 1.33f, -0.31f, 1.76f, -0.84f)
                lineToRelative(1.5f, -1.88f)
                lineToRelative(0.2f, -0.22f)
                curveToRelative(-0.28f, -0.2f, -0.54f, -0.44f, -0.76f, -0.72f)
                lineToRelative(-1.5f, -1.87f)
                curveToRelative(-0.23f, -0.3f, -0.6f, -0.47f, -0.97f, -0.47f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 4.25f)
                close()
            }
        }.build()
        return _Merge16!!
    }

@Suppress("ObjectPropertyName")
private var _Merge16: ImageVector? = null
