package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircle32: ImageVector
    get() {
        if (_PersonCircle32 != null) {
            return _PersonCircle32!!
        }
        _PersonCircle32 = ImageVector.Builder(
            name = "PersonCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(0f, 22.5f)
                curveToRelative(-3.87f, 0f, -7f, -2.43f, -7f, -6.07f)
                arcTo(2.43f, 2.43f, 0f, false, true, 11.43f, 16f)
                horizontalLineToRelative(9.14f)
                arcTo(2.43f, 2.43f, 0f, false, true, 23f, 18.43f)
                curveToRelative(0f, 3.64f, -3.13f, 6.07f, -7f, 6.07f)
                close()
                moveToRelative(0f, -10f)
                arcTo(3.75f, 3.75f, 0f, true, true, 16f, 7f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 7.5f)
                close()
            }
        }.build()
        return _PersonCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle32: ImageVector? = null
