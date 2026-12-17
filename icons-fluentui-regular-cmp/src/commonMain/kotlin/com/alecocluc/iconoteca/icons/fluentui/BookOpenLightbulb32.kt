package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpenLightbulb32: ImageVector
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
                moveTo(12.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 16f, 5.67f)
                arcTo(4.5f, 4.5f, 0f, false, true, 19.5f, 4f)
                horizontalLineTo(28f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10.14f)
                arcToRelative(7f, 7f, 0f, false, false, -2f, -1.18f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 17f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(0.65f)
                curveToRelative(0.3f, 0.36f, 0.64f, 0.7f, 1.02f, 1f)
                lineToRelative(0.2f, 1f)
                horizontalLineTo(19.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.5f, -1.67f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 28f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(13f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 2.97f, 10.12f)
                lineToRelative(-0.17f, 0.88f)
                horizontalLineToRelative(-5.6f)
                lineToRelative(-0.18f, -0.88f)
                arcTo(5.5f, 5.5f, 0f, false, true, 25.5f, 16f)
                close()
                moveTo(4f, 26f)
                horizontalLineToRelative(8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineTo(4f)
                verticalLineToRelative(20f)
                close()
            }
        }.build()
        return _BookOpenLightbulb32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb32: ImageVector? = null
