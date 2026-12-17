package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStarburst20: ImageVector
    get() {
        if (_PersonStarburst20 != null) {
            return _PersonStarburst20!!
        }
        _PersonStarburst20 = ImageVector.Builder(
            name = "PersonStarburst20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.45f, 2.29f)
                lineToRelative(-1f, -0.4f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -3.1f, 1.3f)
                lineToRelative(-0.42f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.77f, 0.77f)
                lineToRelative(-0.98f, 0.43f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -1.28f, 3.1f)
                lineToRelative(0.38f, 1f)
                curveToRelative(0.14f, 0.34f, 0.14f, 0.74f, 0f, 1.09f)
                lineToRelative(-0.38f, 0.99f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, 1.28f, 3.1f)
                lineToRelative(0.98f, 0.43f)
                curveToRelative(0.34f, 0.15f, 0.62f, 0.42f, 0.77f, 0.77f)
                lineToRelative(0.43f, 0.98f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, 3.1f, 1.28f)
                lineToRelative(0.99f, -0.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.1f, 0f)
                lineToRelative(0.99f, 0.4f)
                curveToRelative(1.2f, 0.47f, 2.58f, -0.1f, 3.1f, -1.3f)
                lineToRelative(0.42f, -0.97f)
                curveToRelative(0.15f, -0.35f, 0.43f, -0.62f, 0.78f, -0.77f)
                lineToRelative(0.98f, -0.43f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, 1.28f, -3.1f)
                lineToRelative(-0.39f, -0.99f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.1f)
                lineToRelative(0.39f, -0.99f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -1.29f, -3.1f)
                lineToRelative(-0.97f, -0.43f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.78f, -0.77f)
                lineToRelative(-0.42f, -0.98f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -3.1f, -1.28f)
                lineToRelative(-1f, 0.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.1f, 0f)
                close()
                moveToRelative(0.54f, 2.7f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(2.5f, 5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.68f, 1.5f, 1.5f)
                curveToRelative(0f, 1.12f, -0.46f, 2.02f, -1.21f, 2.62f)
                curveToRelative(-0.74f, 0.6f, -1.73f, 0.89f, -2.79f, 0.89f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.79f, -0.89f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 11.5f)
                curveToRelative(0f, -0.83f, 0.66f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _PersonStarburst20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStarburst20: ImageVector? = null
