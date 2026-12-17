package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Save24: ImageVector
    get() {
        if (_Save24 != null) {
            return _Save24!!
        }
        _Save24 = ImageVector.Builder(
            name = "Save24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(9.96f)
                curveToRelative(0.87f, 0f, 1.7f, 0.34f, 2.3f, 0.95f)
                lineTo(20.05f, 6f)
                curveToRelative(0.6f, 0.6f, 0.95f, 1.43f, 0.95f, 2.3f)
                verticalLineToRelative(9.96f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                close()
                moveTo(5.75f, 4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(-5.25f)
                curveTo(6f, 13.01f, 7f, 12f, 8.25f, 12f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.25f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(8.29f)
                curveToRelative(0f, -0.47f, -0.18f, -0.91f, -0.51f, -1.24f)
                lineTo(16.95f, 5f)
                curveToRelative(-0.26f, -0.26f, -0.6f, -0.43f, -0.95f, -0.49f)
                verticalLineToRelative(2.73f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-4.5f)
                curveTo(8.01f, 9.5f, 7f, 8.5f, 7f, 7.25f)
                verticalLineTo(4.5f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(10.75f, 15f)
                verticalLineToRelative(-5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.25f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-8f, -15f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Save24!!
    }

@Suppress("ObjectPropertyName")
private var _Save24: ImageVector? = null
