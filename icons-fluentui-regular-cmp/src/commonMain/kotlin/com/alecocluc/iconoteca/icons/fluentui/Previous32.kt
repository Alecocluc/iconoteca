package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Previous32: ImageVector
    get() {
        if (_Previous32 != null) {
            return _Previous32!!
        }
        _Previous32 = ImageVector.Builder(
            name = "Previous32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5f)
                close()
                moveToRelative(22f, 1.5f)
                curveToRelative(0f, -2f, -2.23f, -3.19f, -3.9f, -2.07f)
                lineToRelative(-14f, 9.43f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.1f, 18f)
                lineToRelative(14f, 9.56f)
                arcTo(2.5f, 2.5f, 0f, false, false, 28f, 25.5f)
                verticalLineToRelative(-19f)
                close()
                moveToRelative(-2.78f, -0.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.78f, 0.41f)
                verticalLineToRelative(19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, 0.4f)
                lineToRelative(-14f, -9.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.83f)
                lineToRelative(14f, -9.43f)
                close()
            }
        }.build()
        return _Previous32!!
    }

@Suppress("ObjectPropertyName")
private var _Previous32: ImageVector? = null
