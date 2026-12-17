package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowText24: ImageVector
    get() {
        if (_WindowText24 != null) {
            return _WindowText24!!
        }
        _WindowText24 = ImageVector.Builder(
            name = "WindowText24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(4.5f, 7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                close()
                moveToRelative(15f, 1.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(-12.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-9f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _WindowText24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowText24: ImageVector? = null
