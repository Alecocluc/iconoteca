package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.UninstallApp20: ImageVector
    get() {
        if (_UninstallApp20 != null) {
            return _UninstallApp20!!
        }
        _UninstallApp20 = ImageVector.Builder(
            name = "UninstallApp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 17f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-11f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(4.75f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(4.75f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(11f, -6.25f)
                horizontalLineToRelative(-4.75f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(-4.75f)
                close()
                moveToRelative(-6.25f, 0f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(-4.75f)
                close()
                moveToRelative(0f, -1.5f)
                verticalLineTo(4.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(4.75f)
                close()
                moveToRelative(5.03f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.22f, 1.22f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(16.56f, 4.5f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(15.5f, 5.56f)
                lineToRelative(-1.22f, 1.22f)
                close()
            }
        }.build()
        return _UninstallApp20!!
    }

@Suppress("ObjectPropertyName")
private var _UninstallApp20: ImageVector? = null
