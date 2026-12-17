package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowApps24: ImageVector
    get() {
        if (_WindowApps24 != null) {
            return _WindowApps24!!
        }
        _WindowApps24 = ImageVector.Builder(
            name = "WindowApps24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(2.76f)
                lineTo(9f, 20.75f)
                verticalLineTo(19.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                verticalLineTo(9f)
                horizontalLineTo(21f)
                verticalLineTo(6.26f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(19.5f, 7f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7f)
                close()
                moveToRelative(-7.25f, 8.5f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(-3.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(3f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(11.01f, 23f, 10f, 22f, 10f, 20.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                close()
                moveTo(17f, 12.25f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(-1.5f, 9.25f)
                verticalLineTo(17f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.25f)
                close()
                moveTo(17f, 17f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(17f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _WindowApps24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowApps24: ImageVector? = null
