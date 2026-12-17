package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleLock24: ImageVector
    get() {
        if (_PeopleLock24 != null) {
            return _PeopleLock24!!
        }
        _PeopleLock24 = ImageVector.Builder(
            name = "PeopleLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(14f, 8f)
                arcToRelative(3f, 3f, 0f, true, true, 4.45f, 2.63f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.44f, 0.2f)
                arcTo(3f, 3f, 0f, false, true, 14f, 8f)
                close()
                moveToRelative(-0.3f, 6.13f)
                arcTo(2.25f, 2.25f, 0f, false, false, 11.75f, 13f)
                horizontalLineToRelative(-7.5f)
                curveTo(3.01f, 13f, 2f, 14f, 2f, 15.25f)
                verticalLineToRelative(0.28f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 0.01f, 0.2f)
                curveToRelative(0.02f, 0.14f, 0.04f, 0.32f, 0.1f, 0.53f)
                curveToRelative(0.09f, 0.42f, 0.29f, 0.98f, 0.68f, 1.55f)
                curveTo(3.61f, 18.97f, 5.17f, 20f, 8f, 20f)
                curveToRelative(1.8f, 0f, 3.1f, -0.42f, 4f, -1.02f)
                verticalLineTo(16.9f)
                lineToRelative(-0.02f, 0.03f)
                curveToRelative(-0.5f, 0.71f, -1.56f, 1.56f, -3.98f, 1.56f)
                reflectiveCurveToRelative(-3.49f, -0.85f, -3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.52f, -1.43f)
                verticalLineToRelative(-0.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.34f, 0f, 0.63f, 0.23f, 0.72f, 0.54f)
                curveToRelative(0.3f, -0.42f, 0.73f, -0.74f, 1.23f, -0.91f)
                close()
                moveToRelative(0.8f, 0.87f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(2f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _PeopleLock24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLock24: ImageVector? = null
