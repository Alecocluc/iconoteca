package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleLink20: ImageVector
    get() {
        if (_PeopleLink20 != null) {
            return _PeopleLink20!!
        }
        _PeopleLink20 = ImageVector.Builder(
            name = "PeopleLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(6.75f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveTo(1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.55f)
                curveToRelative(-0.3f, 0.29f, -0.54f, 0.63f, -0.71f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.16f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.27f, 0.2f, 0.64f, 0.45f, 1f)
                curveTo(3.49f, 15.2f, 4.5f, 16f, 6.75f, 16f)
                curveToRelative(1.3f, 0f, 2.18f, -0.27f, 2.8f, -0.63f)
                curveToRelative(0.17f, 0.29f, 0.4f, 0.55f, 0.65f, 0.77f)
                curveToRelative(-0.79f, 0.5f, -1.9f, 0.86f, -3.45f, 0.86f)
                curveToRelative(-2.51f, 0f, -3.87f, -0.92f, -4.57f, -1.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, -0.68f, -1.99f)
                verticalLineTo(13f)
                close()
                moveTo(12f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(-0.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PeopleLink20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLink20: ImageVector? = null
