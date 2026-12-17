package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldError20: ImageVector
    get() {
        if (_ShieldError20 != null) {
            return _ShieldError20!!
        }
        _ShieldError20 = ImageVector.Builder(
            name = "ShieldError20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.72f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                curveToRelative(1.94f, 1.3f, 4.03f, 2.1f, 6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, -2.3f, 6.73f, -6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                curveTo(5.31f, 16.23f, 3f, 13.39f, 3f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                close()
                moveTo(10f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 6f)
                close()
                moveToRelative(0f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _ShieldError20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError20: ImageVector? = null
