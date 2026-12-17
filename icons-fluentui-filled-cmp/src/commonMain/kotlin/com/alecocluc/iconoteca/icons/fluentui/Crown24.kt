package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crown24: ImageVector
    get() {
        if (_Crown24 != null) {
            return _Crown24!!
        }
        _Crown24 = ImageVector.Builder(
            name = "Crown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, -0.54f, 1.37f)
                lineToRelative(2.62f, 3.28f)
                curveToRelative(0.07f, 0.1f, 0.2f, 0.12f, 0.3f, 0.07f)
                lineToRelative(2.66f, -1.33f)
                arcToRelative(2f, 2f, 0f, true, true, 2.4f, 1.56f)
                lineToRelative(-1.8f, 9.62f)
                arcTo(1.75f, 1.75f, 0f, false, true, 17.92f, 21f)
                horizontalLineTo(6.08f)
                curveToRelative(-0.84f, 0f, -1.56f, -0.6f, -1.72f, -1.43f)
                lineToRelative(-1.8f, -9.62f)
                arcToRelative(2f, 2f, 0f, true, true, 2.4f, -1.56f)
                lineToRelative(2.65f, 1.33f)
                curveToRelative(0.1f, 0.05f, 0.24f, 0.02f, 0.3f, -0.07f)
                lineToRelative(2.63f, -3.28f)
                arcTo(2f, 2f, 0f, false, true, 12f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-2f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Crown24!!
    }

@Suppress("ObjectPropertyName")
private var _Crown24: ImageVector? = null
