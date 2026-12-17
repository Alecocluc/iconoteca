package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowNew24: ImageVector
    get() {
        if (_WindowNew24 != null) {
            return _WindowNew24!!
        }
        _WindowNew24 = ImageVector.Builder(
            name = "WindowNew24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(8.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.01f, 3.24f)
                arcTo(3.25f, 3.25f, 0f, false, true, 14.75f, 21f)
                horizontalLineToRelative(-6f)
                arcTo(5.75f, 5.75f, 0f, false, true, 3f, 15.25f)
                verticalLineToRelative(-6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3f, -3.24f)
                curveTo(6.14f, 4.33f, 7.55f, 3f, 9.26f, 3f)
                horizontalLineToRelative(8.5f)
                close()
                moveTo(6f, 7.52f)
                curveToRelative(-0.85f, 0.12f, -1.5f, 0.85f, -1.5f, 1.73f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineToRelative(6f)
                curveToRelative(0.88f, 0f, 1.6f, -0.65f, 1.73f, -1.5f)
                horizontalLineTo(9.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 14.75f)
                verticalLineTo(7.52f)
                close()
                moveTo(9.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(7f, 2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.56f)
                lineToRelative(-4.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.22f, -4.22f)
                horizontalLineToRelative(-2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _WindowNew24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew24: ImageVector? = null
