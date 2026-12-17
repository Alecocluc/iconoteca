package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cloud20: ImageVector
    get() {
        if (_Cloud20 != null) {
            return _Cloud20!!
        }
        _Cloud20 = ImageVector.Builder(
            name = "Cloud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, true, 14.72f, 15f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 11.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 5.9f, 7.18f, 4f, 10f, 4f)
                close()
                moveToRelative(0f, 1f)
                curveTo(7.89f, 5f, 6.55f, 6.32f, 6.35f, 8.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 11.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 14f)
                horizontalLineToRelative(9.44f)
                arcTo(2.33f, 2.33f, 0f, false, false, 17f, 11.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, -2.28f, -2.37f)
                horizontalLineToRelative(-0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                curveTo(13.45f, 6.32f, 12.11f, 5f, 10f, 5f)
                close()
            }
        }.build()
        return _Cloud20!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud20: ImageVector? = null
