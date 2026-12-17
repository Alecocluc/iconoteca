package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cursor28: ImageVector
    get() {
        if (_Cursor28 != null) {
            return _Cursor28!!
        }
        _Cursor28 = ImageVector.Builder(
            name = "Cursor28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.51f, 3.55f)
                arcToRelative(0.1f, 0.1f, 0f, false, false, -0.01f, 0.05f)
                verticalLineToRelative(20.75f)
                lineToRelative(4.82f, -5.96f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.24f, 17f)
                horizontalLineToRelative(9.06f)
                lineTo(7.66f, 3.53f)
                arcToRelative(0.1f, 0.1f, 0f, false, false, -0.05f, -0.03f)
                arcToRelative(0.1f, 0.1f, 0f, false, false, -0.05f, 0.01f)
                arcToRelative(0.1f, 0.1f, 0f, false, false, -0.05f, 0.04f)
                close()
                moveTo(6f, 3.6f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 2.6f, -1.24f)
                lineTo(25.5f, 16.03f)
                curveToRelative(1.01f, 0.82f, 0.43f, 2.47f, -0.88f, 2.47f)
                horizontalLineToRelative(-9.37f)
                curveToRelative(-0.68f, 0f, -1.33f, 0.3f, -1.75f, 0.84f)
                lineToRelative(-4.97f, 6.13f)
                arcToRelative(1.42f, 1.42f, 0f, false, true, -2.52f, -0.9f)
                verticalLineTo(3.6f)
                close()
            }
        }.build()
        return _Cursor28!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor28: ImageVector? = null
