package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonWarning28: ImageVector
    get() {
        if (_PersonWarning28 != null) {
            return _PersonWarning28!!
        }
        _PersonWarning28 = ImageVector.Builder(
            name = "PersonWarning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.27f, 24.37f)
                curveToRelative(-0.27f, 0.53f, -0.33f, 1.09f, -0.22f, 1.6f)
                curveTo(7.75f, 25.72f, 4f, 23.24f, 4f, 19.72f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10.46f)
                lineToRelative(-4.19f, 8.37f)
                close()
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(5.16f, 12.83f)
                lineToRelative(-5f, 9.99f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.5f, 27f)
                horizontalLineToRelative(10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -2.18f)
                lineToRelative(-5f, -10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
                moveTo(21f, 17.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning28: ImageVector? = null
