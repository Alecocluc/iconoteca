package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowShield24: ImageVector
    get() {
        if (_WindowShield24 != null) {
            return _WindowShield24!!
        }
        _WindowShield24 = ImageVector.Builder(
            name = "WindowShield24",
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
                horizontalLineToRelative(7.6f)
                arcToRelative(6.45f, 6.45f, 0f, false, true, -1.12f, -1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.69f)
                curveToRelative(0.42f, 0.3f, 0.93f, 0.6f, 1.5f, 0.79f)
                verticalLineTo(6.25f)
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
                moveToRelative(-1.51f, 4.2f)
                curveToRelative(0.65f, 0.65f, 1.9f, 1.68f, 3.45f, 1.9f)
                curveToRelative(0.3f, 0.04f, 0.56f, 0.28f, 0.56f, 0.58f)
                verticalLineToRelative(2.84f)
                curveToRelative(0f, 3.82f, -3.58f, 5.2f, -4.35f, 5.46f)
                curveToRelative(-0.1f, 0.03f, -0.2f, 0.03f, -0.3f, 0f)
                curveToRelative(-0.77f, -0.26f, -4.35f, -1.64f, -4.35f, -5.46f)
                verticalLineToRelative(-2.84f)
                curveToRelative(0f, -0.3f, 0.25f, -0.54f, 0.56f, -0.59f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, 3.45f, -1.9f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.98f, 0f)
                close()
            }
        }.build()
        return _WindowShield24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowShield24: ImageVector? = null
