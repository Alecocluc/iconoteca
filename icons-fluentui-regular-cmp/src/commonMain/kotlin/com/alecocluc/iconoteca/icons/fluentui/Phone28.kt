package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Phone28: ImageVector
    get() {
        if (_Phone28 != null) {
            return _Phone28!!
        }
        _Phone28 = ImageVector.Builder(
            name = "Phone28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 26f)
                horizontalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 2f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(8.5f, 4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.75f)
                close()
                moveTo(12.25f, 21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Phone28!!
    }

@Suppress("ObjectPropertyName")
private var _Phone28: ImageVector? = null
