package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.History20: ImageVector
    get() {
        if (_History20 != null) {
            return _History20!!
        }
        _History20 = ImageVector.Builder(
            name = "History20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(6f, 6f, 0f, true, true, -6f, 5.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, -0.06f)
                verticalLineTo(10f)
                arcTo(7.5f, 7.5f, 0f, true, false, 5f, 4.41f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.03f)
                arcTo(5.98f, 5.98f, 0f, false, true, 10f, 4f)
                close()
                moveToRelative(0.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _History20!!
    }

@Suppress("ObjectPropertyName")
private var _History20: ImageVector? = null
