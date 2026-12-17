package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Planet20: ImageVector
    get() {
        if (_Planet20 != null) {
            return _Planet20!!
        }
        _Planet20 = ImageVector.Builder(
            name = "Planet20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.47f, 7.15f)
                curveToRelative(-0.5f, 0.06f, -0.82f, 0.01f, -1f, -0.06f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, 0.01f, -1.38f)
                curveToRelative(-0.83f, 0.13f, -1.33f, 0.58f, -1.48f, 0.98f)
                arcToRelative(0.78f, 0.78f, 0f, false, false, 0.04f, 0.68f)
                curveToRelative(0.12f, 0.22f, 0.38f, 0.47f, 0.89f, 0.66f)
                curveToRelative(0.6f, 0.23f, 1.56f, 0.2f, 2.92f, -0.15f)
                curveToRelative(1.33f, -0.34f, 2.97f, -0.96f, 4.89f, -1.83f)
                arcToRelative(31.86f, 31.86f, 0f, false, true, 5.06f, -1.9f)
                curveToRelative(1.4f, -0.36f, 2.6f, -0.46f, 3.5f, -0.12f)
                curveToRelative(0.67f, 0.25f, 1.15f, 0.63f, 1.42f, 1.11f)
                curveToRelative(0.26f, 0.49f, 0.28f, 1.03f, 0.1f, 1.52f)
                curveToRelative(-0.35f, 0.9f, -1.33f, 1.57f, -2.6f, 1.65f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -13.82f, 1.86f)
                curveToRelative(0.35f, -0.02f, 0.72f, -0.07f, 1.08f, -0.13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 11.93f, -4.2f)
                curveToRelative(0.5f, -0.05f, 0.82f, 0f, 1f, 0.07f)
                arcToRelative(7.58f, 7.58f, 0f, false, true, -0.01f, 1.38f)
                curveToRelative(0.83f, -0.12f, 1.32f, -0.57f, 1.48f, -0.98f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.04f, -0.69f)
                curveToRelative(-0.12f, -0.22f, -0.38f, -0.47f, -0.88f, -0.65f)
                curveToRelative(-0.61f, -0.23f, -1.57f, -0.2f, -2.92f, 0.15f)
                curveToRelative(-1.33f, 0.34f, -2.97f, 0.96f, -4.89f, 1.84f)
                arcToRelative(31.8f, 31.8f, 0f, false, true, -5.06f, 1.9f)
                curveToRelative(-1.4f, 0.35f, -2.6f, 0.44f, -3.51f, 0.1f)
                arcToRelative(2.57f, 2.57f, 0f, false, true, -1.42f, -1.1f)
                arcToRelative(1.78f, 1.78f, 0f, false, true, -0.1f, -1.52f)
                curveToRelative(0.35f, -0.9f, 1.33f, -1.56f, 2.6f, -1.65f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 13.82f, -1.86f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -1.08f, 0.13f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10f, 3.5f)
                close()
            }
        }.build()
        return _Planet20!!
    }

@Suppress("ObjectPropertyName")
private var _Planet20: ImageVector? = null
