package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarHalf12: ImageVector
    get() {
        if (_StarHalf12 != null) {
            return _StarHalf12!!
        }
        _StarHalf12 = ImageVector.Builder(
            name = "StarHalf12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9.43f)
                lineTo(3.78f, 10.6f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.16f, -0.85f)
                lineToRelative(0.42f, -2.47f)
                lineToRelative(-1.8f, -1.76f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, -1.36f)
                lineToRelative(2.48f, -0.36f)
                lineToRelative(1.11f, -2.25f)
                arcTo(0.8f, 0.8f, 0f, false, true, 6f, 1.1f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.72f, 0.45f)
                lineTo(7.83f, 3.8f)
                lineToRelative(2.49f, 0.36f)
                curveToRelative(0.65f, 0.1f, 0.91f, 0.9f, 0.44f, 1.36f)
                lineToRelative(-1.8f, 1.76f)
                lineToRelative(0.43f, 2.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.17f, 0.85f)
                lineTo(6f, 9.43f)
                close()
                moveToRelative(0f, -7.08f)
                verticalLineTo(8.4f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.37f, 0.1f)
                lineToRelative(1.96f, 1.02f)
                lineToRelative(-0.37f, -2.18f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.23f, -0.7f)
                lineToRelative(1.58f, -1.55f)
                lineToRelative(-2.19f, -0.32f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.6f, -0.43f)
                lineTo(6f, 2.35f)
                close()
            }
        }.build()
        return _StarHalf12!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf12: ImageVector? = null
