package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleMoney24: ImageVector
    get() {
        if (_PeopleMoney24 != null) {
            return _PeopleMoney24!!
        }
        _PeopleMoney24 = ImageVector.Builder(
            name = "PeopleMoney24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(7.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(17f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-5.25f, 8f)
                curveToRelative(0.3f, 0f, 0.59f, 0.06f, 0.85f, 0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.4f, 1.33f)
                horizontalLineTo(4.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.34f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.28f, 0.2f, 0.65f, 0.46f, 1.02f)
                curveToRelative(0.5f, 0.71f, 1.56f, 1.56f, 3.98f, 1.56f)
                curveToRelative(1.4f, 0f, 2.36f, -0.29f, 3f, -0.67f)
                verticalLineToRelative(1.67f)
                curveToRelative(-0.8f, 0.3f, -1.78f, 0.5f, -3f, 0.5f)
                curveToRelative(-2.83f, 0f, -4.39f, -1.03f, -5.2f, -2.2f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -0.8f, -2.27f)
                verticalLineToRelative(-0.28f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0.25f, 2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(9f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-2f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(-7f, -2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(4.5f, 1.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _PeopleMoney24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleMoney24: ImageVector? = null
