package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneShake20: ImageVector
    get() {
        if (_PhoneShake20 != null) {
            return _PhoneShake20!!
        }
        _PhoneShake20 = ImageVector.Builder(
            name = "PhoneShake20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.37f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.5f, -0.86f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 1.63f, 5.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, -0.47f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.25f, -4.33f)
                close()
                moveToRelative(-1f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.5f, -0.87f)
                curveToRelative(1.02f, 0.59f, 1.4f, 1.86f, 0.91f, 2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, -0.42f)
                curveToRelative(0.27f, -0.58f, 0.06f, -1.29f, -0.5f, -1.61f)
                close()
                moveToRelative(-9.74f, 12.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.5f, 0.86f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -1.63f, -5.66f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.88f, 0.46f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 1.25f, 4.33f)
                close()
                moveToRelative(1f, -1.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.5f, 0.87f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.92f, -2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, 0.42f)
                curveToRelative(-0.26f, 0.58f, -0.05f, 1.28f, 0.52f, 1.61f)
                close()
                moveToRelative(5.97f, -10.6f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, -1.17f, -0.7f)
                lineToRelative(-3.7f, 1.01f)
                curveToRelative(-0.52f, 0.14f, -0.84f, 0.7f, -0.7f, 1.25f)
                lineToRelative(2.37f, 8.98f)
                curveToRelative(0.14f, 0.53f, 0.67f, 0.83f, 1.18f, 0.7f)
                lineToRelative(3.68f, -1.01f)
                curveToRelative(0.53f, -0.15f, 0.85f, -0.7f, 0.7f, -1.25f)
                lineTo(11.6f, 4.73f)
                close()
                moveToRelative(-1.43f, -1.66f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, 2.4f, 1.4f)
                lineToRelative(2.36f, 8.97f)
                arcToRelative(2.04f, 2.04f, 0f, false, true, -1.41f, 2.48f)
                lineToRelative(-3.69f, 1f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, -2.4f, -1.4f)
                lineTo(5.07f, 6.57f)
                arcToRelative(2.04f, 2.04f, 0f, false, true, 1.41f, -2.49f)
                lineToRelative(3.69f, -1f)
                close()
                moveToRelative(-0.49f, 11.3f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0.36f, -0.61f)
                lineToRelative(1.79f, -0.48f)
                curveToRelative(0.26f, -0.08f, 0.53f, 0.08f, 0.6f, 0.35f)
                curveToRelative(0.07f, 0.27f, -0.1f, 0.54f, -0.36f, 0.62f)
                lineToRelative(-1.78f, 0.48f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.6f, -0.35f)
                close()
            }
        }.build()
        return _PhoneShake20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneShake20: ImageVector? = null
