package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenLightbulb32: ImageVector
    get() {
        if (_BookOpenLightbulb32 != null) {
            return _BookOpenLightbulb32!!
        }
        _BookOpenLightbulb32 = ImageVector.Builder(
            name = "BookOpenLightbulb32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.82f, 29.4f)
                arcToRelative(2f, 2f, 0f, false, true, -1.96f, 1.6f)
                horizontalLineToRelative(-0.72f)
                arcToRelative(2f, 2f, 0f, false, true, -1.96f, -1.6f)
                lineToRelative(-0.18f, -0.9f)
                horizontalLineToRelative(5f)
                lineToRelative(-0.18f, 0.9f)
                close()
                moveTo(12.25f, 4f)
                curveToRelative(1.52f, 0f, 2.88f, 0.72f, 3.75f, 1.83f)
                arcTo(4.74f, 4.74f, 0f, false, true, 19.75f, 4f)
                horizontalLineToRelative(8f)
                curveTo(28.99f, 4f, 30f, 5f, 30f, 6.25f)
                verticalLineToRelative(9.89f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, -2.5f, -1.35f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-7.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.4f, 0.56f, 0.87f, 1.07f, 1.4f, 1.5f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.2f, 1f)
                horizontalLineToRelative(-1.62f)
                arcTo(4.74f, 4.74f, 0f, false, true, 16f, 26.17f)
                arcTo(4.74f, 4.74f, 0f, false, true, 12.25f, 28f)
                horizontalLineToRelative(-8f)
                curveTo(3.01f, 28f, 2f, 27f, 2f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(8f)
                close()
                moveTo(25.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 2.97f, 10.12f)
                lineToRelative(-0.17f, 0.88f)
                horizontalLineToRelative(-5.6f)
                lineToRelative(-0.18f, -0.88f)
                arcTo(5.5f, 5.5f, 0f, false, true, 25.5f, 16f)
                close()
                moveToRelative(-21f, 9.5f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(19f)
                close()
            }
        }.build()
        return _BookOpenLightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb32: ImageVector? = null
