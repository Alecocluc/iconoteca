package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd32: ImageVector
    get() {
        if (_CallEnd32 != null) {
            return _CallEnd32!!
        }
        _CallEnd32 = ImageVector.Builder(
            name = "CallEnd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.56f, 10.72f)
                curveTo(9.06f, 9.62f, 12.38f, 9f, 16f, 9f)
                curveToRelative(3.61f, 0f, 6.96f, 0.62f, 9.47f, 1.73f)
                curveToRelative(2.44f, 1.08f, 4.4f, 2.78f, 4.52f, 5.08f)
                curveToRelative(0.02f, 0.26f, -0.01f, 0.48f, -0.05f, 0.66f)
                lineToRelative(-0.5f, 2.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.06f, 2.8f)
                lineToRelative(-3.23f, -0.58f)
                arcToRelative(3f, 3f, 0f, false, true, -2.4f, -2.34f)
                lineToRelative(-0.62f, -2.96f)
                arcToRelative(10.1f, 10.1f, 0f, false, false, -6.27f, 0f)
                lineToRelative(-0.61f, 2.96f)
                arcToRelative(3f, 3f, 0f, false, true, -2.4f, 2.34f)
                lineToRelative(-3.23f, 0.58f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.07f, -2.8f)
                lineToRelative(-0.5f, -2.65f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -0.04f, -0.72f)
                curveToRelative(0.16f, -2.28f, 2.11f, -3.97f, 4.55f, -5.05f)
                close()
            }
        }.build()
        return _CallEnd32!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd32: ImageVector? = null
