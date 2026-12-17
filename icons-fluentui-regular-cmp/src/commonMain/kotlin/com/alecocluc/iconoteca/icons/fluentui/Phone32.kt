package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Phone32: ImageVector
    get() {
        if (_Phone32 != null) {
            return _Phone32!!
        }
        _Phone32 = ImageVector.Builder(
            name = "Phone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 7f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(7f, 28.55f, 8.46f, 30f, 10.25f, 30f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(25f, 3.45f, 23.54f, 2f, 21.75f, 2f)
                horizontalLineToRelative(-11.5f)
                close()
                moveTo(9f, 5.25f)
                curveTo(9f, 4.56f, 9.56f, 4f, 10.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-11.5f)
                curveTo(9.56f, 28f, 9f, 27.44f, 9f, 26.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(14f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Phone32!!
    }

@Suppress("ObjectPropertyName")
private var _Phone32: ImageVector? = null
