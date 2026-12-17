package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.History16: ImageVector
    get() {
        if (_History16 != null) {
            return _History16!!
        }
        _History16 = ImageVector.Builder(
            name = "History16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -4.45f, 5.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.21f)
                arcTo(6f, 6f, 0f, true, false, 4f, 3.53f)
                verticalLineToRelative(-0.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.1f)
                arcTo(4.49f, 4.49f, 0f, false, true, 8f, 3.5f)
                close()
                moveToRelative(0.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _History16!!
    }

@Suppress("ObjectPropertyName")
private var _History16: ImageVector? = null
