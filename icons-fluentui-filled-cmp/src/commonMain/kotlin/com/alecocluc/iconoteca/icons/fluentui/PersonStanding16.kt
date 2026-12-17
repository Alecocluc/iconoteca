package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStanding16: ImageVector
    get() {
        if (_PersonStanding16 != null) {
            return _PersonStanding16!!
        }
        _PersonStanding16 = ImageVector.Builder(
            name = "PersonStanding16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 4.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
                moveToRelative(3.5f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.46f, -1.92f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, 4.08f, 0f)
                arcTo(2f, 2f, 0f, false, true, 11f, 6.5f)
                close()
            }
        }.build()
        return _PersonStanding16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStanding16: ImageVector? = null
