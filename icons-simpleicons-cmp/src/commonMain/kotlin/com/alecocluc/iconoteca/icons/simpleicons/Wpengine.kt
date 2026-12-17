package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wpengine: ImageVector
    get() {
        if (_Wpengine != null) {
            return _Wpengine!!
        }
        _Wpengine = ImageVector.Builder(
            name = "Wpengine",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.145f, 0f)
                verticalLineToRelative(5.867f)
                lineTo(9.99f, 7.71f)
                horizontalLineToRelative(4.022f)
                lineToRelative(1.845f, -1.844f)
                verticalLineTo(0f)
                close()
                moveToRelative(8.145f, 0f)
                verticalLineToRelative(5.867f)
                lineToRelative(1.845f, 1.844f)
                horizontalLineToRelative(5.864f)
                verticalLineTo(0.001f)
                close()
                moveTo(1.845f, 0f)
                lineTo(0f, 1.845f)
                verticalLineToRelative(5.866f)
                horizontalLineToRelative(7.712f)
                verticalLineTo(0f)
                close()
                moveTo(0f, 8.146f)
                verticalLineToRelative(7.71f)
                horizontalLineToRelative(5.866f)
                lineToRelative(1.845f, -1.844f)
                verticalLineTo(8.145f)
                close()
                moveToRelative(18.133f, 0f)
                lineTo(16.29f, 9.989f)
                verticalLineToRelative(4.022f)
                lineToRelative(1.845f, 1.845f)
                horizontalLineTo(24f)
                verticalLineTo(8.145f)
                close()
                moveToRelative(-6.147f, 2.75f)
                arcToRelative(1.105f, 1.105f, 0f, false, false, 0.014f, 2.21f)
                arcTo(1.105f, 1.105f, 0f, false, false, 13.105f, 12f)
                arcToRelative(1.105f, 1.105f, 0f, false, false, -1.118f, -1.104f)
                close()
                moveTo(0f, 16.29f)
                verticalLineToRelative(7.71f)
                horizontalLineToRelative(5.866f)
                lineToRelative(1.845f, -1.842f)
                verticalLineToRelative(-4.023f)
                lineToRelative(-1.845f, -1.845f)
                close()
                moveToRelative(9.988f, 0f)
                lineToRelative(-1.843f, 1.845f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.71f)
                verticalLineToRelative(-5.866f)
                lineTo(14.01f, 16.29f)
                close()
                moveToRelative(6.3f, 0f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineToRelative(-5.865f)
                lineToRelative(-1.842f, -1.845f)
                close()
            }
        }.build()
        return _Wpengine!!
    }

@Suppress("ObjectPropertyName")
private var _Wpengine: ImageVector? = null
