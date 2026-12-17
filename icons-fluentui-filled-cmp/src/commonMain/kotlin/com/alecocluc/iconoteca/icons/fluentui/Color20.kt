package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Color20: ImageVector
    get() {
        if (_Color20 != null) {
            return _Color20!!
        }
        _Color20 = ImageVector.Builder(
            name = "Color20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.77f, 3.17f)
                arcToRelative(7.82f, 7.82f, 0f, false, true, 7.93f, -0.18f)
                curveToRelative(3.97f, 2.04f, 5.5f, 6.16f, 4.18f, 10.44f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -2.37f, 3.59f)
                arcToRelative(4.32f, 4.32f, 0f, false, true, -4.2f, 0.8f)
                arcToRelative(3.84f, 3.84f, 0f, false, true, -2.2f, -1.68f)
                curveToRelative(-0.41f, -0.7f, -0.53f, -1.47f, -0.58f, -2.14f)
                lineToRelative(-0.04f, -0.58f)
                lineToRelative(-0.02f, -0.37f)
                curveToRelative(-0.02f, -0.3f, -0.05f, -0.55f, -0.1f, -0.76f)
                arcToRelative(1.16f, 1.16f, 0f, false, false, -0.2f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.4f, -0.24f)
                arcToRelative(1.86f, 1.86f, 0f, false, false, -1.15f, -0.04f)
                curveToRelative(-0.25f, 0.08f, -0.45f, 0.2f, -0.69f, 0.35f)
                lineToRelative(-0.2f, 0.12f)
                curveToRelative(-0.31f, 0.18f, -0.72f, 0.4f, -1.23f, 0.37f)
                arcToRelative(2.91f, 2.91f, 0f, false, true, -1.66f, -0.77f)
                arcToRelative(2.63f, 2.63f, 0f, false, true, -0.94f, -2.12f)
                curveToRelative(0f, -0.79f, 0.25f, -1.63f, 0.62f, -2.43f)
                arcToRelative(9.6f, 9.6f, 0f, false, true, 3.25f, -3.9f)
                close()
                moveToRelative(3.98f, 3.58f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(3f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(15.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _Color20!!
    }

@Suppress("ObjectPropertyName")
private var _Color20: ImageVector? = null
