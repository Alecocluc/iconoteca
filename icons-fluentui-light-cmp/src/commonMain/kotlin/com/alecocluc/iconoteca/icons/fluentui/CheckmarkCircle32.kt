package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CheckmarkCircle32: ImageVector
    get() {
        if (_CheckmarkCircle32 != null) {
            return _CheckmarkCircle32!!
        }
        _CheckmarkCircle32 = ImageVector.Builder(
            name = "CheckmarkCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16f)
                arcToRelative(13f, 13f, 0f, true, true, 26f, 0f)
                arcToRelative(13f, 13f, 0f, false, true, -26f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(6.85f, 10.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-7.65f, 7.64f)
                lineToRelative(-3.65f, -3.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(4f, 4f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(8f, -8f)
                close()
            }
        }.build()
        return _CheckmarkCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle32: ImageVector? = null
