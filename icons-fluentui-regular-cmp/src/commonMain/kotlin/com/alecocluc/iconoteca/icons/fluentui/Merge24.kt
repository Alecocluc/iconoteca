package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Merge24: ImageVector
    get() {
        if (_Merge24 != null) {
            return _Merge24!!
        }
        _Merge24 = ImageVector.Builder(
            name = "Merge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.26f)
                curveToRelative(1f, 0f, 1.95f, 0.4f, 2.65f, 1.1f)
                lineToRelative(2.95f, 2.95f)
                curveToRelative(0.6f, 0.6f, 1.43f, 0.95f, 2.3f, 0.95f)
                horizontalLineToRelative(4.53f)
                lineToRelative(-3.72f, -3.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(5f, 5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.72f, -3.72f)
                horizontalLineToRelative(-4.47f)
                curveToRelative(-0.9f, 0f, -1.75f, 0.37f, -2.36f, 1.01f)
                lineToRelative(-2.68f, 2.82f)
                curveToRelative(-0.7f, 0.75f, -1.69f, 1.17f, -2.72f, 1.17f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.46f)
                curveToRelative(0.62f, 0f, 1.2f, -0.25f, 1.63f, -0.7f)
                lineToRelative(2.68f, -2.82f)
                curveToRelative(0.26f, -0.27f, 0.55f, -0.51f, 0.86f, -0.71f)
                curveToRelative(-0.3f, -0.19f, -0.58f, -0.4f, -0.83f, -0.66f)
                lineTo(8.6f, 8.16f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(3.76f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 6.75f)
                close()
            }
        }.build()
        return _Merge24!!
    }

@Suppress("ObjectPropertyName")
private var _Merge24: ImageVector? = null
