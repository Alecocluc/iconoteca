package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SurfaceHub20: ImageVector
    get() {
        if (_SurfaceHub20 != null) {
            return _SurfaceHub20!!
        }
        _SurfaceHub20 = ImageVector.Builder(
            name = "SurfaceHub20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.26f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.45f)
                lineToRelative(-0.76f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.55f)
                horizontalLineToRelative(2.42f)
                lineToRelative(-0.91f, 6.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.14f)
                lineTo(7.36f, 15f)
                horizontalLineToRelative(3f)
                lineTo(10f, 17.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.14f)
                lineToRelative(0.37f, -2.57f)
                horizontalLineToRelative(2.28f)
                lineToRelative(0.37f, 2.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, -0.14f)
                lineTo(14.08f, 11f)
                horizontalLineToRelative(0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.45f)
                lineToRelative(0.76f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.55f)
                horizontalLineTo(5.26f)
                close()
                moveToRelative(8.23f, 12f)
                horizontalLineToRelative(-1.98f)
                lineToRelative(0.42f, -3f)
                horizontalLineToRelative(1.14f)
                lineToRelative(0.42f, 3f)
                close()
                moveToRelative(-3f, 0f)
                horizontalLineTo(7.51f)
                lineToRelative(0.42f, -3f)
                horizontalLineToRelative(3f)
                lineToRelative(-0.44f, 3f)
                close()
            }
        }.build()
        return _SurfaceHub20!!
    }

@Suppress("ObjectPropertyName")
private var _SurfaceHub20: ImageVector? = null
