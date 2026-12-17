package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Notepad24: ImageVector
    get() {
        if (_Notepad24 != null) {
            return _Notepad24!!
        }
        _Notepad24 = ImageVector.Builder(
            name = "Notepad24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.75f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-3.75f)
                curveTo(15.01f, 16f, 14f, 17f, 14f, 18.25f)
                verticalLineTo(22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineTo(7f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.75f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.75f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3.51f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.2f, 0.25f)
                lineToRelative(-3.81f, 3.81f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.25f, 0.2f)
                verticalLineToRelative(-3.51f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.51f)
                close()
                moveTo(8.25f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.25f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Notepad24!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad24: ImageVector? = null
