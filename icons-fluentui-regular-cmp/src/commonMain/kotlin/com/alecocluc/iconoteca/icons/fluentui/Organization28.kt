package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Organization28: ImageVector
    get() {
        if (_Organization28 != null) {
            return _Organization28!!
        }
        _Organization28 = ImageVector.Builder(
            name = "Organization28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -0.75f, 8.43f)
                verticalLineToRelative(3.07f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(1.82f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-1.82f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.82f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-1.82f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(-3.07f)
                arcTo(4.25f, 4.25f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(-2.75f, 4.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                close()
                moveTo(4.5f, 21.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                close()
                moveTo(20.75f, 19f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _Organization28!!
    }

@Suppress("ObjectPropertyName")
private var _Organization28: ImageVector? = null
