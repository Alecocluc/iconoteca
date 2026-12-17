package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarEdit24: ImageVector
    get() {
        if (_StarEdit24 != null) {
            return _StarEdit24!!
        }
        _StarEdit24 = ImageVector.Builder(
            name = "StarEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 3.1f)
                curveToRelative(-0.49f, -1f, -1.92f, -1f, -2.41f, 0f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineToRelative(2.95f, -1.55f)
                lineToRelative(0.3f, -1.21f)
                curveToRelative(0.07f, -0.28f, 0.17f, -0.55f, 0.3f, -0.8f)
                lineToRelative(-3.98f, 2.1f)
                lineToRelative(0.87f, -5.04f)
                curveToRelative(0.07f, -0.43f, -0.07f, -0.88f, -0.4f, -1.2f)
                lineTo(3.68f, 10.1f)
                lineToRelative(5.05f, -0.74f)
                curveToRelative(0.44f, -0.06f, 0.82f, -0.34f, 1.02f, -0.74f)
                lineTo(12f, 4.04f)
                lineToRelative(2.26f, 4.57f)
                curveToRelative(0.2f, 0.4f, 0.57f, 0.68f, 1.01f, 0.74f)
                lineToRelative(4.45f, 0.65f)
                curveToRelative(0.73f, 0f, 1.46f, 0.24f, 2.05f, 0.72f)
                curveToRelative(0.53f, -0.79f, 0.08f, -1.93f, -0.93f, -2.07f)
                lineToRelative(-5.27f, -0.77f)
                lineTo(13.2f, 3.1f)
                close()
                moveToRelative(4.9f, 8.57f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.58f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.24f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _StarEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _StarEdit24: ImageVector? = null
