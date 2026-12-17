package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonWalking24: ImageVector
    get() {
        if (_PersonWalking24 != null) {
            return _PersonWalking24!!
        }
        _PersonWalking24 = ImageVector.Builder(
            name = "PersonWalking24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.5f)
                arcTo(2.25f, 2.25f, 0f, true, false, 13f, 2f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(-2.64f, -0.08f)
                curveToRelative(0.19f, 0.04f, 0.35f, 0.15f, 0.5f, 0.27f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, 2.9f, 0.72f)
                curveToRelative(0.18f, -0.04f, 0.38f, -0.06f, 0.56f, 0f)
                lineToRelative(0.13f, 0.02f)
                curveToRelative(0.39f, 0.1f, 0.72f, 0.34f, 0.92f, 0.68f)
                lineToRelative(1.33f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.66f, 0.46f)
                lineToRelative(1.43f, 0.29f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.58f, 2.94f)
                lineToRelative(-2.5f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1f, -0.69f)
                lineToRelative(-0.18f, -0.3f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, -0.96f, 0.1f)
                curveToRelative(-0.18f, 0.46f, -0.12f, 0.98f, 0.17f, 1.38f)
                lineToRelative(1f, 1.43f)
                curveToRelative(0.15f, 0.23f, 0.24f, 0.5f, 0.26f, 0.77f)
                lineToRelative(0.25f, 4.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0.18f)
                lineToRelative(-0.2f, -3.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.25f, -0.6f)
                lineToRelative(-0.85f, -0.96f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, -1.47f, 0.25f)
                lineToRelative(-2.1f, 5.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.77f, -1.12f)
                lineToRelative(3.07f, -7.63f)
                lineToRelative(0.05f, -0.17f)
                lineToRelative(0.57f, -1.47f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.87f, -0.36f)
                lineToRelative(-1.26f, 2.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.74f, -1.23f)
                lineToRelative(1.62f, -3.6f)
                curveToRelative(0.17f, -0.37f, 0.47f, -0.66f, 0.85f, -0.8f)
                lineToRelative(3.08f, -1.14f)
                curveToRelative(0.28f, -0.1f, 0.59f, -0.12f, 0.88f, -0.05f)
                lineToRelative(0.5f, 0.13f)
                close()
            }
        }.build()
        return _PersonWalking24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWalking24: ImageVector? = null
