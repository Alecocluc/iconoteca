package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldLock20: ImageVector
    get() {
        if (_ShieldLock20 != null) {
            return _ShieldLock20!!
        }
        _ShieldLock20 = ImageVector.Builder(
            name = "ShieldLock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 12f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(1.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(9.72f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                curveToRelative(1.94f, 1.3f, 4.03f, 2.1f, 6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(4.34f)
                arcTo(3f, 3f, 0f, false, false, 11.5f, 11f)
                verticalLineToRelative(0.06f)
                arcTo(2f, 2f, 0f, false, false, 10f, 13f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.24f, 0.94f)
                lineToRelative(-0.06f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                curveTo(5.31f, 16.23f, 3f, 13.39f, 3f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                close()
            }
        }.build()
        return _ShieldLock20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock20: ImageVector? = null
