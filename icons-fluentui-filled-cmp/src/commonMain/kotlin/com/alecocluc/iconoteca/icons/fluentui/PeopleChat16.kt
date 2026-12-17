package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleChat16: ImageVector
    get() {
        if (_PeopleChat16 != null) {
            return _PeopleChat16!!
        }
        _PeopleChat16 = ImageVector.Builder(
            name = "PeopleChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -2.18f, 8.44f)
                lineToRelative(-1.8f, 0.54f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.5f, -0.5f)
                lineToRelative(0.54f, -1.8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.5f, 7f)
                close()
                moveTo(7.26f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -1.08f, 4.9f)
                curveToRelative(-0.38f, 0.06f, -0.77f, 0.1f, -1.18f, 0.1f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 11.73f, 0.5f, 10.97f, 0.5f, 10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.76f)
                close()
                moveToRelative(2.24f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(5f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.5f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.67f, 3.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.34f, 0f)
                arcTo(2.24f, 2.24f, 0f, false, true, 11.5f, 2.5f)
                close()
            }
        }.build()
        return _PeopleChat16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat16: ImageVector? = null
