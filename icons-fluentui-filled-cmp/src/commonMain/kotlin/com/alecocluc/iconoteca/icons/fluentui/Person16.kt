package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person16: ImageVector
    get() {
        if (_Person16 != null) {
            return _Person16!!
        }
        _Person16 = ImageVector.Builder(
            name = "Person16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, -1.86f, 4f, -5f, 4f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(7f)
                close()
                moveTo(8f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _Person16!!
    }

@Suppress("ObjectPropertyName")
private var _Person16: ImageVector? = null
