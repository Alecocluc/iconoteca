package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarSettings32: ImageVector
    get() {
        if (_StarSettings32 != null) {
            return _StarSettings32!!
        }
        _StarSettings32 = ImageVector.Builder(
            name = "StarSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.23f, 20.96f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, 1.11f, -1.92f)
                lineToRelative(-0.46f, -1.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.73f, -1.63f)
                lineToRelative(1.24f, 1.27f)
                curveToRelative(0.6f, 0.62f, 1.6f, 0.62f, 2.2f, 0f)
                lineToRelative(1.25f, -1.3f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.75f, 1.6f)
                lineToRelative(-0.5f, 1.72f)
                curveToRelative(-0.23f, 0.83f, 0.27f, 1.68f, 1.1f, 1.9f)
                lineToRelative(1.7f, 0.42f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -0.04f, 3.18f)
                lineToRelative(-1.54f, 0.36f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, -1.11f, 1.92f)
                lineToRelative(0.46f, 1.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -2.73f, 1.63f)
                lineToRelative(-1.24f, -1.27f)
                curveToRelative(-0.6f, -0.62f, -1.6f, -0.62f, -2.2f, 0f)
                lineToRelative(-1.25f, 1.3f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -2.75f, -1.6f)
                lineToRelative(0.5f, -1.72f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, -1.1f, -1.9f)
                lineToRelative(-1.7f, -0.42f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, 0.04f, -3.19f)
                lineToRelative(1.54f, -0.35f)
                close()
                moveTo(23f, 25f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(17.35f, 3.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-3.2f, 6.52f)
                lineToRelative(-7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, 2.55f)
                lineToRelative(5.2f, 5.1f)
                lineToRelative(-1.23f, 7.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.18f, 1.58f)
                lineToRelative(4.7f, -2.49f)
                arcToRelative(9.01f, 9.01f, 0f, false, true, 13.07f, -10.2f)
                lineToRelative(1.18f, -1.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.83f, -2.55f)
                lineToRelative(-7.17f, -1.05f)
                lineToRelative(-3.2f, -6.52f)
                close()
            }
        }.build()
        return _StarSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _StarSettings32: ImageVector? = null
