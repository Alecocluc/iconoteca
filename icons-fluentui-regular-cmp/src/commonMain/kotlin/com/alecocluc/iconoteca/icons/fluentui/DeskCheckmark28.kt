package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeskCheckmark28: ImageVector
    get() {
        if (_DeskCheckmark28 != null) {
            return _DeskCheckmark28!!
        }
        _DeskCheckmark28 = ImageVector.Builder(
            name = "DeskCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.87f, 4f)
                curveToRelative(-0.25f, 0.47f, -0.45f, 0.97f, -0.6f, 1.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(9.65f)
                curveToRelative(0.16f, 0.8f, 0.45f, 1.55f, 0.85f, 2.24f)
                verticalLineToRelative(10.01f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.25f, 24f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(9.12f)
                close()
                moveTo(26f, 23.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.4f)
                arcTo(7.53f, 7.53f, 0f, false, false, 26f, 12.6f)
                verticalLineToRelative(10.65f)
                close()
                moveToRelative(-22.5f, -2f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.7f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(10.75f)
                close()
                moveTo(9.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(20.5f, 1f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveToRelative(3.85f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 9.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DeskCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _DeskCheckmark28: ImageVector? = null
