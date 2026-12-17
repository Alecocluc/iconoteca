package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Planet24: ImageVector
    get() {
        if (_Planet24 != null) {
            return _Planet24!!
        }
        _Planet24 = ImageVector.Builder(
            name = "Planet24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -7.46f, 8.27f)
                curveToRelative(-0.72f, 0.06f, -1.2f, 0f, -1.51f, -0.08f)
                arcToRelative(9.13f, 9.13f, 0f, false, true, 0f, -1.4f)
                curveToRelative(-0.7f, 0.1f, -1.12f, 0.43f, -1.32f, 0.75f)
                curveToRelative(-0.23f, 0.38f, -0.2f, 0.8f, 0.12f, 1.12f)
                curveToRelative(0.2f, 0.22f, 0.58f, 0.44f, 1.2f, 0.56f)
                curveToRelative(0.42f, 0.08f, 0.96f, 0.1f, 1.63f, 0.04f)
                curveToRelative(1.62f, -0.15f, 3.92f, -0.83f, 6.99f, -2.43f)
                curveToRelative(3.17f, -1.65f, 5.66f, -2.4f, 7.54f, -2.59f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.02f, 0.06f)
                lineToRelative(0.05f, 0.01f)
                curveToRelative(0.85f, 0.16f, 1.52f, 0.5f, 1.99f, 0.98f)
                curveToRelative(0.83f, 0.86f, 0.88f, 2.04f, 0.31f, 2.96f)
                arcToRelative(3.43f, 3.43f, 0f, false, true, -2.84f, 1.5f)
                arcToRelative(9f, 9f, 0f, false, true, -16.63f, 2.04f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 1.65f, -0.15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 13.72f, -4.9f)
                curveToRelative(0.72f, -0.07f, 1.2f, -0.01f, 1.51f, 0.07f)
                arcToRelative(9.13f, 9.13f, 0f, false, true, 0f, 1.4f)
                curveToRelative(0.7f, -0.1f, 1.12f, -0.43f, 1.32f, -0.75f)
                curveToRelative(0.23f, -0.38f, 0.2f, -0.8f, -0.12f, -1.12f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, -1.34f, -0.58f)
                arcToRelative(5.35f, 5.35f, 0f, false, false, -1.5f, -0.02f)
                curveToRelative(-1.62f, 0.15f, -3.91f, 0.83f, -6.99f, 2.43f)
                curveToRelative(-3.17f, 1.65f, -5.66f, 2.4f, -7.54f, 2.58f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.18f, 0.04f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, -0.88f, -0.1f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -2f, -0.98f)
                arcToRelative(2.36f, 2.36f, 0f, false, true, -0.3f, -2.96f)
                arcToRelative(3.43f, 3.43f, 0f, false, true, 2.84f, -1.5f)
                arcToRelative(9f, 9f, 0f, false, true, 16.63f, -2.04f)
                arcToRelative(10.09f, 10.09f, 0f, false, false, -1.66f, 0.15f)
                arcTo(7.5f, 7.5f, 0f, false, false, 12f, 4.5f)
                close()
            }
        }.build()
        return _Planet24!!
    }

@Suppress("ObjectPropertyName")
private var _Planet24: ImageVector? = null
