package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Heart12: ImageVector
    get() {
        if (_Heart12 != null) {
            return _Heart12!!
        }
        _Heart12 = ImageVector.Builder(
            name = "Heart12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.41f, 2.52f)
                arcToRelative(2.39f, 2.39f, 0f, false, false, -3.2f, 0.2f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, 0f, 3.54f)
                lineTo(5.76f, 9.9f)
                curveToRelative(0.15f, 0.15f, 0.38f, 0.15f, 0.53f, 0f)
                lineToRelative(3.51f, -3.6f)
                curveToRelative(0.95f, -0.98f, 0.95f, -2.56f, 0f, -3.54f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, -3.46f, 0f)
                lineTo(6f, 3.08f)
                lineToRelative(-0.34f, -0.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.25f, -0.22f)
                close()
                moveToRelative(1.64f, 0.92f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 2.02f, 0f)
                curveToRelative(0.57f, 0.6f, 0.57f, 1.56f, 0f, 2.15f)
                lineTo(6.01f, 8.73f)
                lineTo(2.93f, 5.57f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, 0f, -2.14f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 2.01f, 0f)
                lineToRelative(0.34f, 0.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, 0f)
                lineToRelative(0.34f, -0.34f)
                close()
            }
        }.build()
        return _Heart12!!
    }

@Suppress("ObjectPropertyName")
private var _Heart12: ImageVector? = null
